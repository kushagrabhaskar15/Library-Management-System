# 📚 BookVerse  
## Library Management System – Full Stack Application

A **full-stack Library Management System (LMS)** built using **Spring Boot** and a modern frontend stack, designed to manage books, members, staff operations, loans, extensions, fines, and reservations using **clear, real-world business rules**.

This project focuses on **clean backend architecture**, **policy-driven logic**, and a **scalable full-stack design**, rather than simple CRUD functionality.

---

## ✨ Features

### 🧩 Core Modules
- **Book Management**
  - Category, author, publish year
- **Member Management**
  - Borrowing eligibility and history
- **Staff Management**
  - Administrative operations
- **Loan Management**
  - Issue, extend, and return books
  - Fixed loan duration with limited extensions
- **Fine Management**
  - Automatic fine calculation for overdue loans
  - Fine must be paid before extension or return
- **Reservation Management**
  - Reserve books when unavailable
  - Priority-based allocation

---

## 🧠 Business Rules Implemented
- 📅 Fixed loan duration (default: **14 days**)
- 🔁 Limited number of extensions
- ⏳ Extensions calculated from the **original due date**
- 💰 Overdue loans accumulate **daily fines**
- 🚫 Extension blocked until fine is paid
- 🧮 Fine amount calculated dynamically and persisted only on payment
- 📌 Reservation honored before issuing returned books

---

## 🏗 Architecture & Design
- Feature-based (domain-oriented) project structure
- DTO-based API boundaries (entities are never exposed directly)
- Dynamic fine calculation to avoid stale data
- Explicit loan state transitions (ISSUED → OVERDUE → RETURNED)
- **BigDecimal** used for all monetary values
- Clear separation between calculation logic, persistence, and presentation layers
- RESTful API design for frontend integration

---

## 🛠 Tech Stack

### Backend
- Java 21  
- Spring Boot  
- Spring Data JPA (Hibernate)  
- MySQL  
- ModelMapper  

### Frontend
- React (planned / in progress)
- REST API integration
- Component-based UI architecture

### Tools
- Maven  
- Git  

---

## 📂 Project Structure (Simplified)

library-management-system  
├── backend  
│   ├── book  
│   ├── member  
│   ├── staff  
│   ├── loan  
│   ├── fine  
│   ├── reservation  
│   ├── config  
│   ├── exception  
│   └── common  
│
└── frontend  
    ├── components  
    ├── pages  
    ├── services  
    └── utils  

---

## 🚀 Getting Started

### Prerequisites
- Java 21+
- MySQL
- Maven
- Node.js & npm (for frontend)

### Run Backend
cd backend  
mvn spring-boot:run  

### Run Frontend
cd frontend  
npm install  
npm start  

Configure database credentials in `application.properties`.

---

## 📌 Notes
- Backend is fully functional and API-complete
- Frontend integration is ongoing
- Authentication and role-based authorization can be layered on later
- Designed as a portfolio-grade full-stack project

---

## 📄 License
This project is built for **learning and portfolio purposes**.
