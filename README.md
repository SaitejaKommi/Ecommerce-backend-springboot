# E-Commerce Backend API

**Author:** Saiteja
**Project Type:** Academic Assignment
**Technology Stack:** Java, Spring Boot, MySQL

---

## 📌 Project Overview

This project is a **minimal E-Commerce Backend API** developed as part of an in-class academic assignment.
The application simulates a real-world online shopping system where users can browse products, add items to a cart, place orders, and complete payments.

The system also demonstrates **asynchronous payment handling** using webhooks, similar to real production systems.

---

## 🎯 Objectives Achieved

* Product creation and listing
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
* **Database:** MySQL
* **ORM:** Spring Data JPA / Hibernate
* **Payment Gateway:** Razorpay
* **Webhook Endpoint:** `/api/webhooks/payment`

The backend interacts with Razorpay to initiate payments and receives asynchronous webhook callbacks to update payment and order status.

---

## 🧩 Core Features

### 1. Product Management

* Create new products
* Retrieve all available products
* Manage pricing and stock

### 2. Cart Functionality

* Add products to cart
* View cart items for a user
* Clear cart after order creation

### 3. Order Management

* Create orders from cart items
* Calculate total order amount
* Maintain order lifecycle:

  * CREATED
  * PAID
  * FAILED
  * CANCELLED

### 4. Payment Processing

* Create payment for an order
* Integrate Razorpay payment gateway
* Store payment details and status in database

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
6. Razorpay sends webhook callback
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

The project follows a layered architecture separating controllers, services, repositories, and entities.

---

## 🗄️ Database Design (MySQL)

* Tables: USER, PRODUCT, CART_ITEM, ORDER, ORDER_ITEM, PAYMENT
* Relationships implemented using JPA annotations
* Foreign keys maintain data integrity
* Order and Payment linked using one-to-one relationship

---

## 🧪 API Testing

* All APIs tested using **Postman**
* Full purchase flow tested:

  * Product → Cart → Order → Payment → Webhook
* Postman variables used for IDs (userId, productId, orderId)

---

## 🛠️ Technologies Used

* Java
* Spring Boot
* Spring Data JPA (Hibernate)
* MySQL
* Razorpay Java SDK
* Maven
* Postman

---

## 🚀 How to Run the Project

1. Clone the repository
2. Configure MySQL database
3. Update `application.properties` with DB and Razorpay credentials
4. Run `EcommerceApplication.java`
5. Test APIs using Postman

---

## 📘 Learning Outcomes

* REST API design using Spring Boot
* Relational database modeling with MySQL
* JPA entity relationships
* Business logic implementation
* Payment gateway integration
* Webhook-based asynchronous processing

---

## ✅ Conclusion

This project demonstrates a complete backend e-commerce workflow using Spring Boot and MySQL, including real payment integration and webhook-based order status updates. It reflects practical backend development concepts and real-world system design.

---

**Developed by:** Saiteja
**Purpose:** Academic / Learning Project
  
