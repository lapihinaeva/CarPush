# CarPush — Automotive Ecosystem & Expense Aggregator

**CarPush** is a full-stack web application built with **Java 21** and **Spring Boot** as part of a **T-Bank** product case. The platform unifies everyday car-related services and expenses—including fuel, car washes, maintenance, parking, and EV charging—into a single digital ecosystem with instant QR-code payments.

---

## Key Features

* **Unified Automotive Ecosystem:** Aggregates partner services across 5 categories (`GAS_STATION`, `CAR_WASH`, `SERVICE_STATION`, `PARKING`, `CHARGING`) with geolocation coordinates (`lat`/`lng`) and address metadata.
* **QR-Code Payment Flow:** Generates unique payment tokens (`UUID`) per user and renders scannable QR codes using **Google ZXing** for fast checkout at partner locations.
* **Expense & Transaction Tracking:** Records user transactions by partner and service category, providing transparent spending history.
* **User Authentication & Profiles:** Implements registration, login, and session management (`HttpSession`) with role-based user entities (`USER`, `PARTNER`, `ADMIN`).
* **Automated Data Seeding:** Populates initial partner stations on startup via Spring `CommandLineRunner`.

---

## Tech Stack

* **Backend:** Java 21, Spring Boot 3.5 (Spring Web, Spring Data JPA, Validation)
* **Database:** PostgreSQL (Cloud-hosted via Neon), Hibernate ORM
* **QR Generation:** Google ZXing (`core` & `javase` 3.5.3)
* **Frontend:** Thymeleaf, HTML5, CSS3
* **Build & Tools:** Maven, Lombok

---

## Project Architecture

```text
src/main/java/org/example/
├── auth/          # User registration, login, and session authentication
├── config/        # Database seeding (DataInitializer) & app configuration
├── partner/       # Partner entities, categories, geolocation, and REST API
├── transaction/   # Expense recording and transaction management
└── user/          # User profiles, roles, and payment token management
```

---

## Getting Started

### Prerequisites
* **JDK 21** or higher
* **Maven 3.8+**
* **PostgreSQL** database instance

### Configuration
Create or update `src/main/resources/application.properties` with your database credentials:

```properties
server.port=8888
spring.datasource.url=jdbc:postgresql://<HOST>:<PORT>/<DATABASE>?sslmode=require
spring.datasource.username=<YOUR_USERNAME>
spring.datasource.password=<YOUR_PASSWORD>
spring.jpa.hibernate.ddl-auto=update
```

### Run Locally
```bash
git clone https://github.com
cd CarPush
mvn spring-boot:run
```
Once started, open `http://localhost:8888` in your browser.
