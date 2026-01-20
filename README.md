# E-Commerce Backend API

**Author:** Saiteja
**Project Type:** Academic Assignment
**Technology:** Spring Boot, Java, MongoDB

---

## 📌 Project Overview

This project is a **minimal E-Commerce Backend API** developed as part of an in-class academic assignment.
The application simulates a real-world online shopping workflow where users can browse products, add items to a cart, place orders, and complete payments.

The system also demonstrates **asynchronous payment handling** using webhooks, similar to production-grade payment systems.

---

## 🎯 Objectives Achieved

* Product listing and management
* Cart management (add, view, clear items)
* Order creation from cart
* Payment initiation using Razorpay
* Webhook-based payment confirmation  
* Automatic order status updates after payment
* End-to-end API testing using Postman

---

## 🏗️ System Architecture

* **Client:** Postman
* **Backend:** Spring Boot REST API (Port 8080)
* **Database:** MongoDB
* **Payment Gateway:** Razorpay
* **Webhook Endpoint:** `/api/webhooks/payment`

The backend communicates with the payment gateway to initiate payments and receives asynchronous callbacks via webhooks to update order and payment status.

---

## 🧩 Core Features

### 1. Product Management

* Create new products
* Retrieve all available products
* Manage product stock and pricing

### 2. Cart Functionality

* Add products to user cart
* View cart items
* Clear cart after order placement

### 3. Order Management

* Create orders from cart items
* Calculate total order amount
* Maintain order lifecycle (CREATED, PAID, FAILED)

### 4. Payment Processing

* Create payment for an order
* Integrate Razorpay payment gateway
* Store payment details and status

### 5. Webhook Handling

* Receive payment status from Razorpay
* Verify payment authenticity
* Update payment and order status asynchronously

---

## 🔄 Order & Payment Flow

1. Products are created and listed
2. User adds products to cart
3. Order is created from cart (status: CREATED)
4. Payment is initiated for the order
5. Razorpay processes the payment
6. Webhook callback is received
7. Order status is updated to PAID or FAILED

---

## 📂 Project Structure

```
com.example.ecommerce
├── controller
├── service
├── repository
├── model
├── dto
├── webhook
├── config
└── EcommerceApplication.java
```

The project follows a clean layered architecture separating controllers, services, repositories, and models.

---

## 🧪 API Testing

* All APIs were tested using **Postman**
* Postman variables were used for IDs (userId, productId, orderId)
* Complete flow tested from product creation to payment completion

---

## 🛠️ Technologies Used

* Java
* Spring Boot
* Spring Data MongoDB
* Razorpay Java SDK
* Postman
* Maven

---

## 🚀 How to Run the Project

1. Clone the repository
2. Configure MongoDB connection
3. Add Razorpay keys in `application.properties`
4. Run `EcommerceApplication.java`
5. Test APIs using Postman

---

## 📘 Learning Outcomes

* REST API design using Spring Boot
* Backend business logic implementation
* Database relationships and data modeling
* Payment gateway integration
* Webhook-based asynchronous processing
* Real-world e-commerce order flow

---

## ✅ Conclusion

This project demonstrates a complete backend e-commerce flow with real payment integration and webhook handling. It reflects practical backend development concepts and aligns closely with real-world system design patterns.

---

**Developed by:** Saiteja
**Purpose:** Academic / Learning Project
