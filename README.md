# Wells Fargo Investment Management System

A Spring Boot REST application for managing financial advisors, clients, and investment portfolios.

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 2.7.18 |
| ORM | Spring Data JPA + Hibernate |
| Database | H2 (in-memory) |
| Build Tool | Apache Maven 3.9.x |

---

## Project Structure

```
counselor/
├── pom.xml
└── src/
    └── main/
        ├── java/
        │   └── com/wellsfargo/counselor/
        │       ├── CounselorApplication.java        # App entry point
        │       └── entities/
        │           ├── Advisor.java                 # Financial advisor entity
        │           ├── Client.java                  # Client entity
        │           ├── Portfolio.java               # Portfolio entity
        │           └── Security.java                # Security/investment entity
        └── resources/
            └── application.properties               # DB and JPA config
```

---

## Data Model

```
Advisor  ──(1:N)──►  Client  ──(1:1)──►  Portfolio  ──(1:N)──►  Security
```

### Entities

#### Advisor
| Field | Type | Description |
|---|---|---|
| advisorId | Long | Primary key (auto-generated) |
| advisorName | String | Full name of the advisor |
| email | String | Unique email address |

#### Client
| Field | Type | Description |
|---|---|---|
| clientId | Long | Primary key (auto-generated) |
| clientName | String | Full name of the client |
| email | String | Unique email address |
| advisor | Advisor | The advisor managing this client |

#### Portfolio
| Field | Type | Description |
|---|---|---|
| portfolioId | Long | Primary key (auto-generated) |
| createdDate | LocalDate | Date the portfolio was created |
| client | Client | The client who owns this portfolio |

#### Security
| Field | Type | Description |
|---|---|---|
| securityId | Long | Primary key (auto-generated) |
| securityName | String | Name of the security/stock |
| category | String | Category (e.g. Equity, Bond, ETF) |
| purchaseDate | LocalDate | Date of purchase |
| purchasePrice | BigDecimal | Price at time of purchase |
| quantity | int | Number of units held |
| portfolio | Portfolio | The portfolio this security belongs to |

---

## Getting Started

### Prerequisites

- Java JDK 17+
- Apache Maven 3.9+

### Run the Application

Open PowerShell and run:

```powershell
$env:JAVA_HOME = "C:\Program Files\Microsoft\jdk-17.0.19.10-hotspot"
$env:PATH = "C:\Users\yashw\maven\apache-maven-3.9.16\bin;" + $env:PATH
cd "C:\Users\yashw\OneDrive\Desktop\yash\counselor"
mvn spring-boot:run
```

The app starts at: `http://localhost:8080`

---

## H2 Database Console

While the app is running, you can inspect the database in your browser:

**URL:** `http://localhost:8080/h2-console`

| Field | Value |
|---|---|
| JDBC URL | `jdbc:h2:mem:counselordb` |
| Username | `sa` |
| Password | *(leave blank)* |

> Note: The database is in-memory. All data is lost when the app stops.

---

## Database Tables (Auto-created by Hibernate)

```sql
advisor    (advisor_id, advisor_name, email)
client     (client_id, client_name, email, advisor_id)
portfolio  (portfolio_id, created_date, client_id)
security   (security_id, security_name, category, purchase_date, purchase_price, quantity, portfolio_id)
```

---

## Configuration

Located at `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:h2:mem:counselordb
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

spring.jpa.show-sql=true
spring.jpa.hibernate.ddl-auto=create-drop
spring.h2.console.enabled=true
```
