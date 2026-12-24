# Isyro

**A Digital Catalogue Platform for Small Retailers**

Isyro is an actively developed SaaS platform designed to help small retailers create, manage, and share their product catalogues online.

The goal is to make it easier for local businesses to showcase their products digitally, organize inventory information, and connect with potential customers without needing to build or maintain their own website.

> **Project status:** Under active development. Features, architecture, and application workflows are evolving.

## The Problem

Many small retailers still depend on physical catalogues, WhatsApp messages, and manually shared product images to showcase their products.

This can make product discovery, catalogue maintenance, and customer communication difficult.

Isyro aims to provide a centralized digital catalogue where businesses can manage their products and share them with customers.

## Core Features

The following areas are part of the project's development scope:

- **Business Management:** Business profiles and business-specific catalogue management.
- **Product Management:** Create, update, organize, and manage product information.
- **Product Availability:** Represent product availability using `AVAILABLE`, `OUT_OF_STOCK`, and `COMING_SOON` states.
- **Image Management:** Upload and manage product images using Cloudinary.
- **Authentication:** User authentication using Spring Security and JWT.
- **OTP Verification:** Email-based OTP verification workflows.
- **Customer Enquiries:** Allow customers to submit product-related queries.
- **Role-Based Access:** Separate authorization for different user roles.

*The application is not yet complete. Individual features and workflows are still being implemented and tested.*

## Technology Stack

| Component | Technology |
| --- | --- |
| Backend | Java 21 |
| Backend Framework | Spring Boot |
| Security | Spring Security, JWT |
| Persistence | Spring Data JPA, Hibernate |
| Database | MySQL |
| Testing Database | H2 |
| Object Mapping | MapStruct |
| Image Storage | Cloudinary |
| Frontend | React, Vite |
| Build Tool | Maven |

## Architecture

Isyro follows a layered backend architecture to separate responsibilities and make the application easier to maintain and extend.

The backend is organized around the following layers:

- **Controller:** Handles incoming HTTP requests and API responses.
- **Service:** Contains application and business logic.
- **Repository:** Handles database operations.
- **Entity:** Represents persistent domain objects.
- **DTO:** Defines request and response data structures.
- **Mapper:** Handles conversions between entities and DTOs.
- **Security:** Handles authentication and authorization.
- **Configuration:** Contains application and infrastructure configuration.

## Project Structure

```
isyro/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── isyro_backend/
│   │   │       ├── configuration/
│   │   │       ├── controller/
│   │   │       ├── dto/
│   │   │       ├── entity/
│   │   │       ├── enums/
│   │   │       ├── exceptions/
│   │   │       ├── mapper/
│   │   │       ├── repository/
│   │   │       ├── security/
│   │   │       ├── service/
│   │   │       └── otp_service/
│   │   └── resources/
│   │
│   └── test/
│       ├── java/
│       └── resources/
│
├── docs/
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

The frontend is maintained within this repository and is also under active development.

## Getting Started

### Prerequisites

- JDK 21
- Git
- MySQL
- Node.js and npm
- A Cloudinary account for image storage

### Clone the Repository

```
git clone https://github.com/Zubair82187/isyro.git
cd isyro
```

### Backend Setup

1. Configure your local MySQL database.
2. Configure the database connection and required service credentials in your local application configuration.
3. Make sure JDK 21 is installed and selected in your terminal.
4. Build and test the backend:

**Windows:**

```
.\mvnw.cmd clean test
```

**Linux/macOS:**

```
./mvnw clean test
```

### Frontend Setup

Navigate to the frontend directory containing its `package.json` file, install dependencies, and run the development server using the scripts defined in that file.

```
npm install
npm run dev
```

## Development Roadmap

Isyro is being developed incrementally.

- [x] 
  Initial Spring Boot backend structure
- [x] 
  Core domain entities and repositories
- [x] 
  Initial REST API structure
- [x] 
  Initial authentication and security components
- [ ] 
  Complete authentication and OTP workflows
- [x] 
  Complete product and category management
- [ ] 
  Complete business catalogue workflows
- [ ] 
  Complete frontend integration
- [ ] 
  Expand automated test coverage
- [ ] 
  Improve API documentation
- [ ] 
  Add automated CI checks
- [ ] 
  Performance and reliability improvements

## Engineering Approach

The project is developed with an emphasis on:

- Separation of concerns and maintainable architecture.
- Secure authentication and authorization.
- Consistent API design.
- Database integrity and efficient data access.
- Automated testing and iterative improvements.
- Evaluating engineering trade-offs during implementation.

## Future Direction

The long-term vision is to make Isyro a practical digital catalogue solution for small retailers across different product categories, including clothing, footwear, jewellery, electronics accessories, toys, and home decor.

## Author

**Mohammad Zubair**

Software Engineer | Java & Spring Boot

- GitHub: [@Zubair82187](https://github.com/Zubair82187)

---

*Isyro is an independently developed software project and is currently under active development.*
