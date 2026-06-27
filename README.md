# Vehicle Rental System

A RESTful Vehicle Rental System built using Spring Boot, Spring Data JPA, Hibernate, and PostgreSQL. The application allows customers to rent cars and bikes, manages vehicle availability, processes bookings and returns, calculates late charges, and records damage reports.

---

# Features

## Customer Management

* Register Customer
* View All Customers

## Vehicle Management

* Add Vehicle
* View All Vehicles
* View Available Vehicles
* Support for Cars and Bikes

## Booking Management

* Book Vehicle
* Return Vehicle
* View Booking History

## Rental Rules

* Vehicle Availability Management
* Automatic Late Charge Calculation
* Damage Report Tracking

---

# Tech Stack

## Backend

* Java 17
* Spring Boot 3
* Spring Data JPA
* Hibernate

## Database

* PostgreSQL

## Utilities

* Lombok
* Validation

## Build Tool

* Maven

---

# Project Structure

```text
src/main/java/com/rental
│
├── controller
│   ├── CustomerController.java
│   ├── VehicleController.java
│   └── BookingController.java
│
├── dto
│   ├── CustomerRequest.java
│   ├── VehicleRequest.java
│   └── BookingRequest.java
│
├── entity
│   ├── Customer.java
│   ├── Vehicle.java
│   ├── Booking.java
│   ├── VehicleType.java
│   └── BookingStatus.java
│
├── repository
│   ├── CustomerRepository.java
│   ├── VehicleRepository.java
│   └── BookingRepository.java
│
├── service
│   ├── CustomerService.java
│   ├── VehicleService.java
│   └── BookingService.java
│
│
└── VehicleRentalSystemApplication.java
```

---

# Database Design

## customers

| Column | Type    |
| ------ | ------- |
| id     | BIGINT  |
| name   | VARCHAR |
| email  | VARCHAR |
| phone  | VARCHAR |

---

## vehicles

| Column         | Type    |
| -------------- | ------- |
| id             | BIGINT  |
| brand          | VARCHAR |
| model          | VARCHAR |
| vehicle_number | VARCHAR |
| vehicle_type   | VARCHAR |
| price_per_day  | NUMERIC |
| available      | BOOLEAN |

---

## bookings

| Column               | Type    |
| -------------------- | ------- |
| id                   | BIGINT  |
| customer_id          | BIGINT  |
| vehicle_id           | BIGINT  |
| start_date           | DATE    |
| expected_return_date | DATE    |
| actual_return_date   | DATE    |
| late_charge          | NUMERIC |
| status               | VARCHAR |
| damage_reported      | BOOLEAN |

---

# Entity Relationships

```text
Customer
     │
     └──────── Booking
                    │
                    └──────── Vehicle
```

---

# Vehicle Types

```java
CAR
BIKE
```

---

# Booking Status

```java
BOOKED
RETURNED
CANCELLED
```

---

# API Endpoints

## Customer APIs

### Create Customer

```http
POST /api/customers
```

Request

```json
{
  "name":"Aman",
  "email":"aman@gmail.com",
  "phone":"9876543210"
}
```

---

### Get Customers

```http
GET /api/customers
```

---

## Vehicle APIs

### Add Vehicle

```http
POST /api/vehicles
```

Request

```json
{
  "brand":"Honda",
  "model":"City",
  "vehicleNumber":"MH12AB1234",
  "vehicleType":"CAR",
  "pricePerDay":2000
}
```

---

### Get All Vehicles

```http
GET /api/vehicles
```

---

### Get Available Vehicles

```http
GET /api/vehicles/available
```

---

## Booking APIs

### Book Vehicle

```http
POST /api/bookings
```

Request

```json
{
  "customerId":1,
  "vehicleId":1,
  "startDate":"2026-06-28",
  "expectedReturnDate":"2026-06-30"
}
```

---

### Return Vehicle

```http
PUT /api/bookings/{id}/return?damage=false
```

Example

```http
PUT /api/bookings/1/return?damage=false
```

---

### View Booking History

```http
GET /api/bookings
```

---

# Rental Workflow

```text
Register Customer
        │
Add Vehicle
        │
Vehicle Available
        │
Customer Books Vehicle
        │
Vehicle Becomes Unavailable
        │
Customer Returns Vehicle
        │
Late Charge Calculation
        │
Damage Report (Optional)
        │
Vehicle Available Again
```

---

# Business Rules

## Vehicle Booking

* Vehicle must be available before booking.
* Once booked, the vehicle is marked as unavailable.

---

## Vehicle Return

* Vehicle becomes available again.
* Booking status changes to `RETURNED`.
* Actual return date is recorded.

---

## Late Charge Calculation

Late charge is calculated using:

```text
Late Charge = Price Per Day × Number of Late Days
```

Example

```text
Price Per Day = ₹2000

Late Days = 3

Late Charge = ₹6000
```

---

## Damage Report

Supported values

```text
true

false
```

---

# PostgreSQL Configuration

## Create Database

```sql
CREATE DATABASE vehicle_rental;
```

---

## application.properties

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/vehicle_rental
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8080
```

---

# Running the Application

## Build

### Windows

```powershell
.\mvnw.cmd clean install
```

### Linux / macOS

```bash
./mvnw clean install
```

---

## Run

### Windows

```powershell
.\mvnw.cmd spring-boot:run
```

### Linux / macOS

```bash
./mvnw spring-boot:run
```

---

# Sample PostgreSQL Data

## Customer

```sql
INSERT INTO customers(name,email,phone)
VALUES
('Aman','aman@gmail.com','9876543210');
```

---

## Vehicle

```sql
INSERT INTO vehicles(brand,model,vehicle_number,vehicle_type,price_per_day,available)
VALUES
('Honda','City','MH12AB1234','CAR',2000,true),
('Royal Enfield','Classic 350','MH14XY5678','BIKE',800,true);
```

---

## Booking

```sql
INSERT INTO bookings(
customer_id,
vehicle_id,
start_date,
expected_return_date,
status,
late_charge,
damage_reported)
VALUES
(1,1,'2026-06-28','2026-06-30','BOOKED',0,false);
```

---

# Verification Queries

```sql
SELECT * FROM customers;

SELECT * FROM vehicles;

SELECT * FROM bookings;
```

---

# Suggested GitHub Screenshots

```text
01-create-customer.png
02-add-car.png
03-add-bike.png
04-get-all-vehicles.png
05-available-vehicles.png
06-book-vehicle.png
07-booking-history.png
08-return-vehicle.png
09-return-with-damage.png
10-customers-table.png
11-vehicles-table.png
12-bookings-table.png
```

---

# Skills Demonstrated

* Spring Boot REST APIs
* PostgreSQL
* Spring Data JPA
* Hibernate ORM
* Entity Relationships
* DTO Pattern
* Repository Pattern
* Service Layer Architecture
* Vehicle Availability Management
* Booking Workflow
* Return Processing
* Date-Based Business Logic
* Late Charge Calculation
* Damage Report Management
* Business Rule Validation
* Maven

---

# What I Learned

* One-to-Many Entity Relationships
* Rental Booking Workflow
* Vehicle Availability Management
* Date Calculations with `LocalDate`
* Late Fee Calculation
* Business Rule Implementation
* REST API Development
* PostgreSQL Integration
* Spring Boot Project Architecture

---

# Author

**Aman**

**Java Backend Developer**

Spring Boot | PostgreSQL | Hibernate | REST APIs | Booking Systems | Fleet Management
