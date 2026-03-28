# Appointment Booking API

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.3-green)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue)
![Tests](https://img.shields.io/badge/Tests-passing-brightgreen)

A RESTful API simulating a bank's customer appointment booking system. Customers can book meetings with bank advisors, and the system prevents double booking, manages availability, and tracks appointment lifecycle from scheduling to completion.

---

## What is this?

In modern banking, customers need to book appointments with advisors for services like mortgage consultations, investment advice, or account opening. This API simulates the backend system managing that process — directly mirroring real systems used in production banking environments.

---

## Features

- Register bank advisors with specializations
- Book appointments with double booking prevention
- Cancel or complete appointments
- Filter appointments by advisor, customer, status or topic
- Basic authentication security on all endpoints
- Auto-generated Swagger UI documentation
- Full unit and integration test coverage

---

## Tech Stack

- **Java 17**
- **Spring Boot 3.2.3**
- **Spring Data JPA**
- **Spring Security** (HTTP Basic Auth)
- **PostgreSQL** (production)
- **H2** (testing)
- **Swagger / OpenAPI 3.0**
- **JUnit 5**
- **Lombok**
- **Maven**

---

## Architecture

```
AppointmentController  →  AppointmentService  →  AppointmentRepository  →  PostgreSQL
AdvisorController      →  AdvisorService      →  AdvisorRepository
        ↑                        ↑
   Validation (DTO)          Business Logic
                         (double booking check)
```

Clean layered architecture:

- `controller/` — HTTP request and response handling
- `service/` — business logic including double booking prevention
- `repository/` — database access via Spring Data JPA
- `model/` — JPA entities (Advisor, Appointment)
- `dto/` — request and response transfer objects
- `enums/` — AppointmentStatus, AppointmentTopic
- `config/` — security configuration

---

## API Endpoints

### Advisors

| Method | Endpoint             | Description            |
| ------ | -------------------- | ---------------------- |
| POST   | `/api/advisors`      | Register a new advisor |
| GET    | `/api/advisors`      | Get all advisors       |
| GET    | `/api/advisors/{id}` | Get advisor by ID      |

### Appointments

| Method | Endpoint                                | Description                                 |
| ------ | --------------------------------------- | ------------------------------------------- |
| POST   | `/api/appointments`                     | Book a new appointment                      |
| GET    | `/api/appointments`                     | Get all appointments                        |
| GET    | `/api/appointments/{id}`                | Get appointment by ID                       |
| GET    | `/api/appointments/advisor/{advisorId}` | Get by advisor                              |
| GET    | `/api/appointments/customer/{email}`    | Get by customer email                       |
| GET    | `/api/appointments/status/{status}`     | Filter by SCHEDULED / CANCELLED / COMPLETED |
| GET    | `/api/appointments/topic/{topic}`       | Filter by topic                             |
| POST   | `/api/appointments/{id}/cancel`         | Cancel appointment                          |
| POST   | `/api/appointments/{id}/complete`       | Complete appointment                        |

---

## Appointment Topics

`MORTGAGE` `SAVINGS` `INVESTMENTS` `ACCOUNT_OPENING` `LOAN` `GENERAL`

---

## Getting Started

### Prerequisites

- Java 17
- PostgreSQL
- Maven

### 1. Clone the repository

```bash
git clone https://github.com/jaunesnysis/appointment-api.git
cd appointment-api
```

### 2. Create the database

```bash
psql postgres
CREATE DATABASE appointmentdb;
CREATE USER appointmentuser WITH PASSWORD 'appointmentpass';
GRANT ALL PRIVILEGES ON DATABASE appointmentdb TO appointmentuser;
GRANT ALL ON SCHEMA public TO appointmentuser;
\q
```

### 3. Run the application

```bash
./mvnw spring-boot:run
```

### 4. Open Swagger UI

```
http://localhost:8080/swagger-ui/index.html
```

Login with:

- **Username:** `admin`
- **Password:** `admin123`

---

## Example Usage

### 1. Create an advisor

```bash
curl -u admin:admin123 -X POST http://localhost:8080/api/advisors \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Marta",
    "lastName": "Kazlauskienė",
    "email": "marta@seb.lt",
    "specialization": "MORTGAGE"
  }'
```

### 2. Book an appointment

```bash
curl -u admin:admin123 -X POST http://localhost:8080/api/appointments \
  -H "Content-Type: application/json" \
  -d '{
    "customerName": "Jonas Jonaitis",
    "customerEmail": "jonas@example.com",
    "customerPhone": "+37061234567",
    "advisorId": 1,
    "appointmentTime": "2026-04-15T10:00:00",
    "topic": "MORTGAGE",
    "notes": "First time buyer"
  }'
```

### 3. Approve the appointment

```bash
curl -u admin:admin123 -X POST http://localhost:8080/api/appointments/1/complete
```

---

## Appointment Lifecycle

```
Customer books appointment
          ↓
   Status: SCHEDULED
          ↓
    Advisor meets customer
       ↙           ↘
COMPLETED         CANCELLED
```

---

## Double Booking Prevention

The system automatically prevents scheduling two appointments with the same advisor at the same time. Attempting to do so returns an error:

```json
{
  "error": "Advisor is not available at this time"
}
```

---

## Running Tests

```bash
./mvnw test
```
