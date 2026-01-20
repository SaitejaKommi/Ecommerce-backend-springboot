package com.example.Ecommerce.dto;

import lombok.Data;

@Data
public class PaymentWebhookRequest {
    private String orderId;
    private String paymentId;
    private String status;
}
