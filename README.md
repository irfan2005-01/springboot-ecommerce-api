# 🛒 E-Commerce Backend REST API & Management Console

A robust, enterprise-grade e-commerce backend service built using **Spring Boot**, **Spring Data JPA**, and an embedded **H2 Database Engine**. This project implements a fully decoupling REST architecture alongside an interactive dark-themed developer administration panel.

---

## 🏗️ Architectural Overview
The system follows a strict **Layered Controller-Service-Repository** pattern to isolate responsibilities:
* **Controller Layer:** Exposes pure RESTful JSON endpoints (`/api/products`, `/api/cart`) handling HTTP status mappings.
* **Service Layer:** Executes core transaction-safe business logic via `@Transactional` scopes (stock calculation, checkout routines).
* **Repository Layer:** Interacts with persistence engines utilizing Spring Data JPA abstraction rules to generate automatic runtime queries.
* **Model/Entity Layer:** Maps structured Java objects to relational memory tables via Hibernate ORM definitions.

---

## 🛠️ Tech Stack & Dependencies
* **Core Backend Framework:** Java 17+, Spring Boot 3.x
* **Database Engine:** In-Memory H2 Database
* **ORM Integration:** Spring Data JPA / Hibernate
* **Management Panel UI:** HTML5, CSS3, Asynchronous JavaScript (Fetch API)
* **Build Pipeline:** Apache Maven (Wrapper included)

---

## 🚀 Key Features Implemented
1.  **Dynamic Component Scanning & Auto-Configuration:** Clean contextual alignments across complex data models.
2.  **Relational Entity Association Mapping:** Established `@ManyToOne` bindings between independent cart line-items and operational stock products.
3.  **State Synchronization Dashboard:** A custom-engineered frontend administration console served directly via static resource pipelines (`/index.html`) to visualize application states in real-time.
4.  **Transaction Security Hooks:** Isolated boundary logic ensuring stock is preserved or rolled back safely during multiple concurrent ordering actions.

---

## 💻 How to Clone and Run Locally

### 1. Prerequisites
Ensure you have Java 17+ and Maven configured on your operating system.

### 2. Clone the Repository
```bash
**git clone [https://github.com/irfan2005-01/springboot-ecommerce-api.git](https://github.com/irfan2005-01/springboot-ecommerce-api.git)
cd springboot-ecommerce-api
### 3. Run the Server Instance
Bash
./mvnw clean spring-boot:run
### 4. Direct Mapped Port Routes
Live Management UI Console: http://localhost:8080/

Database Core H2 Engine UI: http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:testdb)

Product Fetch API Route: http://localhost:8080/api/products**
