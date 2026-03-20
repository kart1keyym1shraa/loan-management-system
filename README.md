# Loan Management System (Spring Boot)

## 📌 Overview

This is a backend-based Loan Management System built using Spring Boot. It provides secure authentication, loan processing, and payment tracking functionalities.

The system is designed to simulate real-world banking workflows including loan application, approval, repayment, and status tracking.

---

## 🚀 Features

* 🔐 JWT-based Authentication & Authorization
* 👤 User Registration & Login
* 💰 Loan Application System
* ✅ Admin Loan Approval / Rejection
* 📊 Loan Status Tracking
* 💳 EMI Payment Module
* 🔄 Token-based session handling

---

## 🛠 Tech Stack

* Java
* Spring Boot
* Spring Security (JWT)
* MySQL
* Maven
* Postman (API Testing)

---

## 📂 Project Structure

* `auth` → Authentication & Security
* `loan` → Loan Application & Processing
* `payment` → EMI Payment Handling
* `config` → Security Configuration
* `exception` → Global Exception Handling

---

## 🔐 Authentication Flow

1. User registers
2. User logs in → receives JWT token
3. Token is used in Authorization header:
   Bearer <token>
4. Secured APIs are accessed using this token

---

## 📡 API Endpoints (Sample)

### Auth APIs

* POST /api/auth/register
* POST /api/auth/login

### Loan APIs

* POST /api/loan/apply
* GET /api/loan/user
* PUT /api/loan/approve (Admin)

### Payment APIs

* POST /api/payment/pay
* GET /api/payment/history

---

## ▶️ How to Run

1. Clone the repository
2. Open in IntelliJ / any IDE
3. Configure MySQL in `application.properties`
4. Run the Spring Boot application
5. Use Postman to test APIs

---

## 📸 API Testing (Postman)

All APIs have been tested using Postman.

👉 Postman Collection is included in this repository:

* Import the collection file
* Use the provided endpoints
* Add JWT token for secured APIs

---

## 🔮 Future Improvements

* Blog / Legal Judgement Section
* Email Notifications
* Frontend (React)
* Role-based dashboards

---

## 👨‍💻 Author

Kartikey Mishra

---

## ⭐ Note

This project demonstrates backend development skills including authentication, REST API design, and database handling in a real-world use case.
