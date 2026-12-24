# Isyro – System Architecture

## 1. What Is Isyro?

Isyro is a digital catalogue platform designed for small retailers.

A retailer can use the platform to manage business information, organize products, upload product images, and make product information available digitally.

Customers can browse a retailer's catalogue and send enquiries about products.

The project is currently in its backend development phase. The frontend application has not been started yet.

## 2. How the System Works

At a high level, Isyro consists of a backend application, a relational database, and an external image storage service.

```mermaid
flowchart TD
    A["Business Owner / Customer"]
    B["API Client"]
    C["Isyro Backend - Spring Boot"]
    D[("MySQL Database")]
    E["Cloudinary Image Storage"]

    A --> B
    B -->|"HTTP Requests"| C
    C -->|"Read / Write Data"| D
    C -->|"Upload / Retrieve Images"| E
    C -->|"HTTP Responses"| B
    B --> A
```

**What each component does:**

- **API Client:** Sends requests to the backend. Currently, APIs can be accessed using tools such as Postman. A React frontend is planned.
- **Spring Boot Backend:** Processes requests, applies business rules, handles authentication, and coordinates data operations.
- **MySQL:** Stores application data, including users, businesses, products, and customer enquiries.
- **Cloudinary:** Stores product images instead of storing image files directly in the database.

## 3. Backend Architecture

The backend follows a layered architecture. Each layer has a specific responsibility.

```mermaid
flowchart TD
    A["Incoming HTTP Request"]
    B["Controller Layer"]
    C["Service Layer"]
    D["Repository Layer"]
    E[("MySQL Database")]
    F["External Services"]
    G["HTTP Response"]

    A --> B
    B --> C
    C --> D
    D <--> E
    C <--> F
    C --> B
    B --> G
```

### Layer 1: Controller

**Responsibility:** Handles HTTP requests and sends HTTP responses.

When a client calls an API endpoint, the corresponding controller receives the request and passes the required data to the service layer.

Current controllers:

| Controller | Responsibility |
|---|---|
| AuthController | Authentication and account-related requests |
| BusinessController | Business-related operations |
| ProductController | Product management operations |
| CustomerQueryController | Customer product enquiry operations |

### Layer 2: Service

**Responsibility:** Contains the application's business logic.

The service layer processes requests received from controllers. It performs application-level operations and communicates with repositories or external services.

Current services:

| Service | Responsibility |
|---|---|
| AuthService | Authentication and account workflows |
| BusinessService | Business-related operations |
| ProductService | Product management logic |
| CustomerQueryService | Customer enquiry processing |
| CloudinaryService | Product image storage operations |
| BusinessUserDetailsService | Loading user details for Spring Security |

### Layer 3: Repository

**Responsibility:** Communicates with the database.

Repositories use Spring Data JPA to perform database operations without requiring repetitive SQL queries for common CRUD operations.

Current repositories:

- AuthRepository
- BusinessRepository
- ProductRepository
- CutomerQueryRepository
- OtpChallengeRepository

### Layer 4: Entity

**Responsibility:** Represents the application's persistent data.

Current entities:

- `User` – Represents an application user.
- `Business` – Represents a registered business.
- `Product` – Represents a product listed by a business.
- `CustomerQuery` – Represents a customer enquiry.
- `OtpChallenge` – Represents an OTP verification challenge.

## 4. Example: How a Product Is Created

The following flow explains how a product creation request is expected to move through the backend.

```mermaid
sequenceDiagram
    participant Client
    participant Controller as ProductController
    participant Service as ProductService
    participant Cloudinary
    participant Repository as ProductRepository
    participant DB as MySQL

    Client->>Controller: Send product request
    Controller->>Service: Pass validated request
    Service->>Cloudinary: Upload product image
    Cloudinary-->>Service: Return image URL
    Service->>Repository: Save product details
    Repository->>DB: Insert product record
    DB-->>Repository: Saved product
    Repository-->>Service: Return product
    Service-->>Controller: Return response
    Controller-->>Client: HTTP response
```

This is an architectural illustration of the intended flow. Exact implementation details may differ as the code evolves.

## 5. Authentication and Security

Isyro includes authentication and security components built around Spring Security and JWT.

Current security-related components:

| Component | Purpose |
|---|---|
| JwtUtil | JWT-related token operations |
| JwtFilter | Processes JWT authentication in the security filter chain |
| AuthService | Handles authentication and account workflows |
| BusinessUserDetailsService | Loads user details for authentication |
| OtpChallenge | Stores OTP challenge data |
| OtpDeliveryService | Defines the OTP delivery abstraction |
| EmailOtpDeliveryService | Implements email-based OTP delivery |

The project also defines an `Authority` enum for representing user authorities.

Authentication and OTP workflows are still being developed and should not be considered fully production-ready.

## 6. External Services

### MySQL

The primary relational database. It stores application records such as users, businesses, products, and customer enquiries.

### Cloudinary

An external cloud service used to store product images. The backend communicates with Cloudinary through `CloudinaryService`.

### Email OTP Delivery

The backend contains an OTP delivery interface and an email delivery implementation for account verification workflows.

## 7. Technology Stack

| Component | Technology |
|---|---|
| Programming Language | Java |
| Backend Framework | Spring Boot |
| Security | Spring Security, JWT |
| ORM | Hibernate |
| Data Access | Spring Data JPA |
| Database | MySQL |
| Object Mapping | MapStruct |
| Image Storage | Cloudinary |
| Build Tool | Maven |
| Testing | JUnit, Spring Boot Test |

## 8. Current Project Structure

```text
isyro-backend/
├── docs/
│   └── account-registration-and-otp.md
├── src/
│   ├── main/
│   │   ├── java/isyro_backend/
│   │   │   ├── configuration/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── entity/
│   │   │   ├── enums/
│   │   │   ├── exceptions/
│   │   │   ├── helper_classes/
│   │   │   ├── mapper/
│   │   │   ├── otp_service/
│   │   │   ├── repository/
│   │   │   ├── security/
│   │   │   └── service/
│   │   └── resources/
│   └── test/
│       ├── java/
│       └── resources/
├── pom.xml
├── mvnw
└── README.md
```

## 9. Development Roadmap

The project is actively being developed. The following areas represent planned development work:

- Complete and validate authentication and OTP workflows.
- Expand automated test coverage.
- Improve API documentation.
- Develop the React frontend.
- Integrate the frontend with the backend.
- Improve overall application reliability and maintainability.

## 10. Architecture Principles

The backend is organized around the following principles:

1. **Separation of concerns:** Controllers, services, and repositories have distinct responsibilities.
2. **Reusable components:** Shared functionality is separated into dedicated services and utilities.
3. **Data transfer objects:** DTOs separate API request/response structures from database entities.
4. **Centralized exception handling:** Common error handling is managed through the exception-handling layer.
5. **Extensibility:** The backend structure is intended to support a future frontend and additional platform features.

---

**Project:** Isyro  
**Current Stage:** Backend Development  
**Backend:** Java and Spring Boot