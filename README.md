# 🏦 SmartBank — Banking Management System

![Java](https://img.shields.io/badge/Java-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?logo=springboot&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate-59666C?logo=hibernate&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?logo=apachemaven&logoColor=white)
![Status](https://img.shields.io/badge/Status-In%20Development-blue)


![Stars](https://img.shields.io/github/stars/riteshwagare/SmartBank?style=flat)
![Watchers](https://img.shields.io/github/watchers/riteshwagare/SmartBank?style=flat)
![Forks](https://img.shields.io/github/forks/riteshwagare/SmartBank?style=flat)
![Open Issues](https://img.shields.io/github/issues/riteshwagare/SmartBank?style=flat)
![Last Commit](https://img.shields.io/github/last-commit/riteshwagare/SmartBank?style=flat)
![Followers](https://img.shields.io/github/followers/riteshwagare?style=flat)

## 📖 Overview

SmartBank is a Java-based banking management backend built using Spring Boot, Spring Data JPA, Hibernate and MySQL. It demonstrates layered architecture, database operations, banking business logic and transactional consistency.

The project is being developed incrementally as a hands-on backend engineering learning project. The current milestone covers Spring Boot and Spring Data JPA; REST APIs and security are planned for later milestones.

## ✨ Implemented Features

### Customer Management
- Register, retrieve, update and delete customers.
- Retrieve all customers and count customer records.

### Account Management
- Create bank accounts associated with customers.
- Retrieve account details and customer accounts.
- Check account balances and deactivate accounts.

### Transaction Management
- Deposit and withdraw money.
- Transfer money between accounts.
- Validate transaction amounts and account status.
- Check available balance before withdrawals and transfers.
- Maintain successful transaction records and timestamps.
- Use `@Transactional` to support atomic operations and rollback on runtime failures.

### Advanced Spring Data JPA
- CRUD operations using `JpaRepository`.
- Derived query methods, JPQL and native SQL queries.
- Pagination and sorting.
- Transaction filtering by status, type and amount range.
- Account-specific transaction history.
- Aggregate queries using `SUM`.
- Dynamic searching using Query by Example (QBE).

## 🛠️ Technology Stack

| Technology | Purpose |
| --- | --- |
| Java | Programming language |
| Spring Boot | Application configuration and dependency injection |
| Spring Data JPA | Repository and persistence layer |
| Hibernate | Object-relational mapping (ORM) |
| MySQL | Relational database |
| Lombok | Reduce boilerplate Java code |
| Maven | Build and dependency management |
| IntelliJ IDEA | Development environment |
| Git & GitHub | Version control |

## 🏗️ Application Architecture

```mermaid
flowchart TD
    A[BankRunner - CommandLineRunner] --> B[Service Layer]
    B --> C[CustomerService]
    B --> D[AccountService]
    B --> E[TransactionService]
    C --> F[CustomerRepository]
    D --> G[AccountRepository]
    E --> G
    E --> H[TransactionRepository]
    F --> I[Spring Data JPA / Hibernate]
    G --> I
    H --> I
    I --> J[(MySQL Database)]
```

## 📁 Project Structure

```text
SmartBank/
├── src/main/java/tej/practice/SmartBank/
│   ├── entity/
│   │   ├── Customer.java
│   │   ├── Account.java
│   │   └── Transaction.java
│   ├── repository/
│   │   ├── CustomerRepository.java
│   │   ├── AccountRepository.java
│   │   └── TransactionRepository.java
│   ├── service/
│   │   ├── CustomerService.java
│   │   ├── AccountService.java
│   │   └── TransactionService.java
│   ├── BankRunner.java
│   └── SmartBankApplication.java
├── src/main/resources/
│   └── application.properties
├── pom.xml
└── README.md
```

## 🗄️ Database Design

| Table | Description |
| --- | --- |
| `customer_tbl` | Customer information |
| `account_tbl` | Bank account information, customer IDs, balances and status |
| `transaction_tbl` | Transaction type, amount, sender/receiver account IDs, status and timestamp |

Logical associations are shown below; this diagram does not assert that database foreign-key constraints or JPA relationship annotations are already implemented.

```mermaid
flowchart LR
    C[customer_tbl] -->|customer ID| A[account_tbl]
    A -->|sender or receiver account ID| T[transaction_tbl]
```

## 🚀 Getting Started

### Prerequisites

- JDK compatible with the version configured in `pom.xml`
- Maven or the included Maven Wrapper
- MySQL Server
- Git

### 1. Clone the repository

```bash
git clone https://github.com/riteshwagare/SmartBank.git
cd SmartBank
```

### 2. Create the database

```sql
CREATE DATABASE IF NOT EXISTS shivtej;
```

### 3. Configure the database connection

Example configuration for `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/shivtej
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update
```

Set the environment variables `DB_USERNAME` and `DB_PASSWORD` locally. Never commit real database credentials. The `update` schema setting is intended for local development only.

### 4. Run the application

Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

Linux/macOS:

```bash
./mvnw spring-boot:run
```

Alternatively, run `SmartBankApplication.java` in IntelliJ IDEA.

The current version uses `BankRunner` for console-based demonstrations, not HTTP endpoints. Review its test operations before enabling it, and use existing test records where required. Disable its `@Component` annotation when automatic execution is not needed.

## 📅 Development Roadmap

- [x] Spring Core and dependency injection
- [x] Spring Boot application setup
- [x] Spring Data JPA and MySQL integration
- [x] Customer and account management
- [x] Banking transactions and rollback demonstration
- [x] Pagination, sorting and advanced JPA queries
- [ ] Spring Web MVC and REST APIs
- [ ] DTOs, request validation and global exception handling
- [ ] Concurrency control and duplicate transaction prevention
- [ ] Spring Security, JWT and role-based access
- [ ] Microservices and API Gateway
- [ ] Apache Kafka and event-driven architecture
- [ ] Docker and Kubernetes
- [ ] Automated testing and API documentation

## ⚠️ Current Limitations

SmartBank is an educational project, not a production banking system. Authentication, authorization, concurrency protection, idempotency and comprehensive automated testing are not yet implemented. Do not use it to process real financial transactions.

## 📈 Development Activity

| Milestone | Implementation | Status |
| --- | --- | --- |
| Day 1 | Spring Boot, customer and account management | Completed |
| Day 2 | Banking transactions, rollback and advanced JPA queries | Completed |
| Next milestone | Spring Web MVC and REST APIs | Learning in progress |

[Commit history](https://github.com/riteshwagare/SmartBank/commits/main/) · [Issues and feedback](https://github.com/riteshwagare/SmartBank/issues) · [Pull requests](https://github.com/riteshwagare/SmartBank/pulls)

## 📊 Developer Activity

![GitHub Stats](https://github-readme-stats.vercel.app/api?username=riteshwagare&show_icons=true&theme=tokyonight)

![Top Languages](https://github-readme-stats.vercel.app/api/top-langs/?username=riteshwagare&layout=compact&theme=tokyonight)

![GitHub Streak](https://streak-stats.demolab.com?user=riteshwagare&theme=tokyonight)

Activity cards are provided by external services and may occasionally be unavailable. Language statistics reflect repository code, not proficiency.

## 👨‍💻 Developer

**GitHub:** [riteshwagare](https://github.com/riteshwagare)

---

*Built as a hands-on Java backend development project, with new features added as learning progresses.*
