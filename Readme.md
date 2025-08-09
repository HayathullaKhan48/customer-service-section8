# Customer Service Section8

A Spring Boot microservice to manage customer data securely,
following a clean layered architecture and including features like password hashing,
enum-based status, and timestamp management.

---

##  Features

* RESTful API endpoints
* Encrypted password storage using SHA-256
* Enum-based status (`ACTIVE`, `INACTIVE`)
* Auto-managed creation and update timestamps
* Clean multi-layered architecture
* Spring Data JPA for database interaction
* MySQL integration
* Modular codebase with DTOs, utility classes, constants, and enums
* `Lombok` for boilerplate reduction

---

##  Tech Stack

* Spring Boot
* Spring Web
* Spring Data JPA
* Lombok
* MySQL
* Java 17+

---

##  API Endpoints

### 1. **Create Customer**

* **Method**: `POST`
* **URL**: `http://localhost:8081/api/customer/v1/create`
* **Request Body**:

```json
{
  "userName": "Hayathulla",
  "customerAge": 24,
  "customerMobileNumber": "6304474604",
  "customerEmailAddress": "Hayathulla@gmail.com",
  "customerAddress": "Chinnamandem",
  "password": "password123123"
}

```

* **Response Body**:
```json
{
  "code": 201,
  "message": "CREATED",
  "data": {
            "customerId": 1,
            "userName": "Hayathulla",
            "customerAge": 24,
            "customerEmailAddress": "Hayathulla@gmail.com",
            "customerMobileNumber": "6304474604",
            "customerAddress": "Chinnamandem",
            "userStatus": "ACTIVE",
            "createdDate": "2025-08-08T19:07:59.303067",
            "updatedDate": "2025-08-08T19:07:59.303067"
  }
}
```
---

### 2. **Get All Customers**

* **Method**: `GET`
* **URL**: `http://localhost:8081/api/customer/v1/getAllData`
* **Response Body**:
```json
{
  "code": 200,
  "message": "OK",
  "data": [
    {
      "customerId": 1,
      "userName": "Hayathulla",
      "customerAge": 24,
      "customerEmailAddress": "Hayathulla@gmail.com",
      "customerMobileNumber": "6304474604",
      "customerAddress": "Chinnamandem",
      "userStatus": "ACTIVE",
      "createdDate": "2025-08-08T19:07:59.303067",
      "updatedDate": "2025-08-08T19:07:59.303067"
    },
    {
      "customerId": 2,
      "userName": "Sufiyan",
      "customerAge": 16,
      "customerEmailAddress": "Sufiyan@gmail.com",
      "customerMobileNumber": "9515421910",
      "customerAddress": "Arab streetChinnamandem",
      "userStatus": "INACTIVE",
      "createdDate": "2025-08-08T19:10:29.772269",
      "updatedDate": "2025-08-08T20:13:27.623617"
    },
    {
      "customerId": 3,
      "userName": "Arzoo",
      "customerAge": 18,
      "customerEmailAddress": "Arzoo@gmail.com",
      "customerMobileNumber": "1234567890",
      "customerAddress": "Rayachoty",
      "userStatus": "ACTIVE",
      "createdDate": "2025-08-08T19:11:15.852452",
      "updatedDate": "2025-08-08T20:28:38.660316"
    }
  ]
}
```

---

### 3. **Get Customer By Mobile Number**

* **Method**: `GET`
* **URL**: `http://localhost:8081/api/customer/v1/getByMobile/9182299568`
* **Response**:
```json
{
  "code": 200,
  "message": "OK",
  "data": {
    "customerId": 2,
    "userName": "Sufiyan",
    "customerAge": 16,
    "customerEmailAddress": "Sufiyan@gmail.com",
    "customerMobileNumber": "9515421910",
    "customerAddress": "Arab streetChinnamandem",
    "userStatus": "INACTIVE",
    "createdDate": "2025-08-08T19:10:29.772269",
    "updatedDate": "2025-08-08T20:13:27.623617"
  }
}
```

---

### 4. **Get Customer By Username**

* **Method**: `GET`
* **URL**: `http://localhost:8081/api/customer/v1/getByUserName/Sufiyan`
```json
{
  "code": 200,
  "message": "OK",
  "data": {
    "customerId": 2,
    "userName": "Sufiyan",
    "customerAge": 16,
    "customerEmailAddress": "Sufiyan@gmail.com",
    "customerMobileNumber": "9515421910",
    "customerAddress": "Arab streetChinnamandem",
    "userStatus": "INACTIVE",
    "createdDate": "2025-08-08T19:10:29.772269",
    "updatedDate": "2025-08-08T20:13:27.623617"
  }
}
```

---

### 5. **Get Customer By Email Address**

* **Method**: `GET`
* **URL**: `http://localhost:8081/api/customer/v1/getByEmailAddress/Arzoo@gmail.com`
```json
{
  "code": 200,
  "message": "OK",
  "data": {
    "customerId": 3,
    "userName": "Arzoo",
    "customerAge": 18,
    "customerEmailAddress": "Arzoo@gmail.com",
    "customerMobileNumber": "1234567890",
    "customerAddress": "Rayachoty",
    "userStatus": "ACTIVE",
    "createdDate": "2025-08-08T19:11:15.852452",
    "updatedDate": "2025-08-08T20:41:55.018943"
  }
}
```

---

### 6. **Update Customer Details**

* **Method**: `PUT`
* **URL**: `http://localhost:8080/api/customer/v1/update`
* **Request Body**:

```json
{
  "userName": "HayathullaUpdated",
  "customerAge": 25,
  "customerMobileNumber": "6304474604",
  "customerEmailAddress": "Hayathulla10@gmail.com",
  "customerAddress": "kadapa",
  "password": "01010101001"
}

```

* **Response Body**:
```json
{
  "code": 200,
  "message": "OK",
  "data": {
    "customerId": 1,
    "userName": "HayathullaUpdated",
    "customerAge": 25,
    "customerEmailAddress": "Hayathulla10@gmail.com",
    "customerMobileNumber": "6304474604",
    "customerAddress": "kadapa",
    "userStatus": "ACTIVE",
    "createdDate": "2025-08-08T19:07:59.303067",
    "updatedDate": "2025-08-08T21:12:26.112418"
  }
}
```

---

### 7. **Delete Customer (Soft Delete)**

* **Method**: `DELETE`
* **URL**: `http://localhost:8081/api/customer/v1/delete/9515421910`
* **Response Body**: `
```json
{
  "code": 200,
  "message": "OK",
  "data": {
    "customerId": 2,
    "userName": "Sufiyan",
    "customerAge": 16,
    "customerEmailAddress": "Sufiyan@gmail.com",
    "customerMobileNumber": "9515421910",
    "customerAddress": "Arab streetChinnamandem",
    "userStatus": "INACTIVE",
    "createdDate": "2025-08-08T19:10:29.772269",
    "updatedDate": "2025-08-08T20:50:36.393451"
  }
}
```

---

### 8. **Patch Mobile Number**

* **Method**: `PATCH`
* **URL**: `http://localhost:8081/api/customer/v1/updateMobileNumber/3/1234567890`
* **Response Body**:
```json
{
  "code": 201,
  "message": "CREATED",
  "data": {
    "customerId": 3,
    "userName": "Arzoo",
    "customerAge": 18,
    "customerEmailAddress": "Arzoo@gmail.com",
    "customerMobileNumber": "1234567890",
    "customerAddress": "Rayachoty",
    "userStatus": "ACTIVE",
    "createdDate": "2025-08-08T19:11:15.852452",
    "updatedDate": "2025-08-08T20:41:55.018943"
  }
}
```

---

##  Database Schema

**Table**: `customer_details_section8`

| Field Name     | Type      | Description                  |
|----------------|-----------|------------------------------|
| id             | bigint    | Primary Key (Auto-generated) |
| user\_name     | varchar   | Customer name                |
| mobile\_number | varchar   | Customer mobile number       |
| email\_address | varchar   | Customer email               |
| customer\_age  | int       | Customer age                 |
| password       | varchar   | Encrypted password           |
| user\_status   | varchar   | Enum: `ACTIVE`, `INACTIVE`   |
| created\_date  | timestamp | Record creation timestamp    |
| updated\_date  | timestamp | Last update timestamp        |

---

##  Password Hashing

* Passwords are auto-generated and hashed using **SHA-256** before saving.
* Format: 10 characters with at least 1 uppercase, lowercase, digit, and special character.

---

##  Project Structure

```
customer-service-section7
|── constant               # Constants like password characters, length
|── controller             # REST controllers for endpoints
|── enums                  # Enum for CustomerStatus
|── entity/model           # JPA Entity - CustomerModel
|── repository             # Spring Data JPA repository
|── request                # Request DTOs
|── response               # Response DTOs
|── service                # Interfaces and implementations
|── util                   # Utility class for password hashing
── CustomerServiceSection7Application.java
```

---

##  Enum - CustomerStatus

```java
public enum CustomerStatus {
    ACTIVE,
    INACTIVE
}
```

---

##  Important Classes & Purpose

| Class                 | Purpose                                   |
|-----------------------|-------------------------------------------|
| `CustomerController`  | Handles all REST API requests             |
| `CustomerService`     | Service interface for business logic      |
| `CustomerServiceImpl` | Implementation of business logic          |
| `CustomerModel`       | Entity class for JPA table mapping        |
| `CustomerRequest`     | DTO for input requests                    |
| `CustomerResponse`    | DTO for output responses                  |
| `CustomerUtil`        | Utility for password generation & hashing |
| `Constant`            | Constant values used across application   |
| `CustomerRepository`  | Extends `JpaRepository` for DB operations |

---

##  How to Run

1. Create database:

   ```sql
   CREATE DATABASE customer_db8;
   ```
2. Update `application.properties` with MySQL credentials.
3. Run Spring Boot Application.
4. Test using **Postman** or any REST client.

---

##  Future Enhancements
* Add input validation annotations (`@NotNull`, `@Email`, etc.)
* Centralized global exception handling
* Add JWT-based authentication
* Full Swagger/OpenAPI documentation
* Implement pagination for `getAllData`

---