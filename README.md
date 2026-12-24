# Anti-Fraud System

A RESTful backend application designed to detect potentially fraudulent financial transactions using rule-based validation, transaction correlation, and adaptive transaction limits.

The system supports role-based access control, transaction history management, and a feedback mechanism that dynamically adjusts fraud detection thresholds based on manual transaction reviews.

## Technologies

- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- H2 Database
- Gradle
- Lombok
- Jakarta Bean Validation
- REST API

## Key Features

### Fraud Detection

Each transaction is evaluated against multiple fraud detection rules:

- Transaction amount validation
- Suspicious IP address detection
- Stolen credit card detection
- Credit card validation using the Luhn algorithm
- IP address correlation within a one-hour time window
- Geographic region correlation within a one-hour time window

Based on the validation results, the system assigns one of three statuses:

| Status | Description |
|---|---|
| `ALLOWED` | Transaction is considered legitimate |
| `MANUAL_PROCESSING` | Transaction requires manual review |
| `PROHIBITED` | Transaction is considered potentially fraudulent |

When multiple rules are triggered, the system selects the most restrictive result and provides the corresponding reasons.

### Adaptive Transaction Limits

The system dynamically adjusts transaction amount thresholds based on feedback provided by support specialists.

Initial transaction limits:

| Transaction amount | Result |
|---|---|
| 1–200 | ALLOWED |
| 201–1500 | MANUAL_PROCESSING |
| Above 1500 | PROHIBITED |

When a support specialist submits feedback, the system recalculates the corresponding thresholds.

Updated limits are persisted in the database and restored automatically after an application restart.

### Authentication and Authorization

Authentication is implemented using Spring Security and HTTP Basic Authentication.

Passwords are securely hashed using BCrypt.

The application supports three user roles:

| Role | Responsibilities |
|---|---|
| ADMINISTRATOR | User management, role assignment, account locking and unlocking |
| MERCHANT | Transaction submission |
| SUPPORT | Transaction history, feedback processing, suspicious IP and stolen card management |

### Transaction History

All valid transactions are stored in the database, including prohibited transactions.

Support specialists can:

- Retrieve the complete transaction history.
- Retrieve transactions associated with a specific credit card.
- Review original transaction results.
- Submit feedback for previously evaluated transactions.

## Architecture

The application follows a layered architecture with separated responsibilities:

- **Controller Layer** — HTTP request handling and response generation.
- **Service Layer** — business logic and fraud detection.
- **Repository Layer** — database access using Spring Data JPA.
- **Entity Layer** — persistent domain models.
- **DTO Layer** — request and response data representation.
- **Security Layer** — authentication and authorization.
- **Validation Layer** — input validation and custom validation rules.

## Design Patterns

### Command Pattern

The Command Pattern is used to encapsulate transaction limit adjustment operations.

Implemented commands include:

- `IncreaseAllowedCommand`
- `DecreaseAllowedCommand`
- `IncreaseManualCommand`
- `DecreaseManualCommand`

Each command encapsulates a specific limit adjustment operation, separating feedback processing from the threshold calculation logic.

### Builder Pattern

The Builder Pattern is used to construct transaction DTOs, improving readability and simplifying the creation of objects containing multiple fields.

### Dependency Injection

Spring's dependency injection mechanism is used to manage application components and their dependencies.

## API Endpoints

### User Management

| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/auth/user` | Public |
| GET | `/api/auth/list` | ADMINISTRATOR, SUPPORT |
| DELETE | `/api/auth/user/{username}` | ADMINISTRATOR |
| PUT | `/api/auth/role` | ADMINISTRATOR |
| PUT | `/api/auth/access` | ADMINISTRATOR |

### Transactions

| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/antifraud/transaction` | MERCHANT |
| PUT | `/api/antifraud/transaction` | SUPPORT |
| GET | `/api/antifraud/history` | SUPPORT |
| GET | `/api/antifraud/history/{number}` | SUPPORT |

### Suspicious IP Addresses

| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/antifraud/suspicious-ip` | SUPPORT |
| GET | `/api/antifraud/suspicious-ip` | SUPPORT |
| DELETE | `/api/antifraud/suspicious-ip/{ip}` | SUPPORT |

### Stolen Credit Cards

| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/antifraud/stolencard` | SUPPORT |
| GET | `/api/antifraud/stolencard` | SUPPORT |
| DELETE | `/api/antifraud/stolencard/{number}` | SUPPORT |

## API Examples

### Submit a Transaction

`POST /api/antifraud/transaction`

Request:

```json
{
  "amount": 150,
  "ip": "192.168.1.1",
  "number": "4000000000000002",
  "region": "ECA",
  "date": "2026-12-24T14:00:00"
}
```

Example response:

```json
{
  "result": "ALLOWED",
  "info": "none"
}
```

### Submit Transaction Feedback

`PUT /api/antifraud/transaction`

Request:

```json
{
  "transactionId": 1,
  "feedback": "MANUAL_PROCESSING"
}
```

Example response:

```json
{
  "transactionId": 1,
  "amount": 150,
  "ip": "192.168.1.1",
  "number": "4000000000000002",
  "region": "ECA",
  "date": "2026-12-24T14:00:00",
  "result": "ALLOWED",
  "feedback": "MANUAL_PROCESSING"
}
```

### Retrieve Transaction History

`GET /api/antifraud/history`

Returns a list of stored transactions, including their original results and submitted feedback.

## Getting Started

Clone the repository:

```bash
git clone https://github.com/Waleri-gigabyte/AntiFraudApplication.git
cd AntiFraudApplication
```

Run the application using Gradle:

```bash
./gradlew bootRun
```

For Windows:

```bash
gradlew.bat bootRun
```

The application is available at:

```
http://localhost:28852
```

API endpoints can be tested using Postman or any other HTTP client.

The first registered user receives the ADMINISTRATOR role. Subsequent users receive the MERCHANT role and must be unlocked by an administrator before accessing protected endpoints.

## Testing

The application was tested using the Hyperskill automated test suite and manual API testing with Postman.

Test coverage includes:

- Authentication and authorization
- User role management
- Account locking and unlocking
- Transaction validation
- Fraud detection rules
- Transaction correlation
- Feedback processing
- Dynamic threshold adjustment
- Transaction history
- Database persistence after application restart

**All 156 passed.**
