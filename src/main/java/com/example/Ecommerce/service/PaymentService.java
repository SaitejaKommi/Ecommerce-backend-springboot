package com.example.Ecommerce.service;

import com.example.Ecommerce.dto.PaymentRequest;
import com.example.Ecommerce.model.Order;
import com.example.Ecommerce.model.Payment;
import com.example.Ecommerce.repository.OrderRepository;
import com.example.Ecommerce.repository.PaymentRepository;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.Utils;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderService orderService;

    private final RazorpayClient razorpayClient;

    @Value("${razorpay.key.secret}")
    private String razorpaySecret;

    public PaymentService(
            PaymentRepository paymentRepository,
            OrderRepository orderRepository,
            OrderService orderService,
            @Value("${razorpay.key.id}") String razorpayKeyId,
            @Value("${razorpay.key.secret}") String razorpayKeySecret) throws RazorpayException {
        this.paymentRepository = paymentRepository;
        this.orderRepository = orderRepository;
        this.orderService = orderService;
        this.razorpayClient = new RazorpayClient(razorpayKeyId, razorpayKeySecret);
    }

    /**
     * Create Razorpay order for payment
     */
    @Transactional
    public JSONObject createPayment(PaymentRequest request) {
        try {
            // Validate order exists and is in CREATED status
            Order order = orderRepository.findById(request.getOrderId())
                    .orElseThrow(() -> new RuntimeException("Order not found"));

            if (!"CREATED".equals(order.getStatus())) {
                throw new RuntimeException("Order is not in CREATED status. Current status: " + order.getStatus());
            }

            // Create Razorpay order
            JSONObject orderRequest = new JSONObject();
            orderRequest.put("amount", (int) (request.getAmount() * 100)); // Amount in paise
            orderRequest.put("currency", "INR");
            orderRequest.put("receipt", "order_rcptid_" + request.getOrderId());

            com.razorpay.Order razorpayOrder = razorpayClient.orders.create(orderRequest);

            // Create payment record
            Payment payment = new Payment();
            payment.setOrderId(request.getOrderId());
            payment.setAmount(request.getAmount());
            payment.setStatus("PENDING");
            payment.setRazorpayOrderId(razorpayOrder.get("id"));

            Payment savedPayment = paymentRepository.save(payment);

            // Prepare response
            JSONObject response = new JSONObject();
            response.put("razorpayOrderId", razorpayOrder.get("id").toString());
            response.put("amount", ((Number) razorpayOrder.get("amount")).intValue());
            response.put("currency", razorpayOrder.get("currency").toString());
            response.put("orderId", request.getOrderId());
            response.put("paymentId", savedPayment.getId());

            return response;

        } catch (RazorpayException e) {
            throw new RuntimeException("Failed to create Razorpay order: " + e.getMessage(), e);
        }
    }

    /**
     * Verify payment signature from Razorpay
     */
    @Transactional
    public boolean verifyPayment(String razorpayOrderId, String razorpayPaymentId, String razorpaySignature) {
        try {
            // Verify signature
            JSONObject options = new JSONObject();
            options.put("razorpay_order_id", razorpayOrderId);
            options.put("razorpay_payment_id", razorpayPaymentId);
            options.put("razorpay_signature", razorpaySignature);

            boolean isValid = Utils.verifyPaymentSignature(options, razorpaySecret);

            if (isValid) {
                // Update payment record
                Payment payment = paymentRepository.findByRazorpayOrderId(razorpayOrderId)
                        .orElseThrow(() -> new RuntimeException("Payment not found for Razorpay Order ID: " + razorpayOrderId));

                payment.setRazorpayPaymentId(razorpayPaymentId);
                payment.setRazorpaySignature(razorpaySignature);
                payment.setStatus("SUCCESS");
                paymentRepository.save(payment);

                // Update order status
                orderService.updateOrderStatus(payment.getOrderId(), "PAID");

                return true;
            }

            return false;

        } catch (RazorpayException e) {
            throw new RuntimeException("Payment verification failed: " + e.getMessage(), e);
        }
    }

    /**
     * Handle payment failure
     */
    @Transactional
    public void handlePaymentFailure(String razorpayOrderId, String errorReason) {
        Optional<Payment> paymentOpt = paymentRepository.findByRazorpayOrderId(razorpayOrderId);

        if (paymentOpt.isPresent()) {
            Payment payment = paymentOpt.get();
            payment.setStatus("FAILED");
            paymentRepository.save(payment);

            // Update order status
            orderService.updateOrderStatus(payment.getOrderId(), "FAILED");
        }
    }

    /**
     * Get payment by order ID
     */
    public Payment getPaymentByOrderId(String orderId) {
        return paymentRepository.findByOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("Payment not found for order: " + orderId));
    }

    /**
     * Legacy webhook handler - can be removed if not needed
     */
    @Deprecated
    public void handleWebhook(String orderId, String paymentId, String status) {
        Payment payment = paymentRepository.findByOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        payment.setStatus(status);
        paymentRepository.save(payment);

        if ("SUCCESS".equals(status)) {
            orderService.updateOrderStatus(orderId, "PAID");
        } else {
            orderService.updateOrderStatus(orderId, "FAILED");
        }
    }
}