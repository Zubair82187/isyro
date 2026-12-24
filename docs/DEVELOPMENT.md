# Isyro – Development Setup

This guide explains how to configure and run the Isyro backend locally.

## 1. Prerequisites

Install the following:

- JDK 21
- MySQL Server
- Git
- IntelliJ IDEA (recommended)

## 2. Clone the Repository

```bash
git clone https://github.com/Zubair82187/isyro.git
cd isyro
```

## 3. Create the Database

Open MySQL and create a database:

```sql
CREATE DATABASE isyro;
```

## 4. Configure Environment Variables

The application uses environment variables for database credentials, Cloudinary, JWT, and email configuration.

Set the following variables in your local development environment:

| Variable | Description |
|---|---|
| DB_NAME | MySQL database name |
| DB_USER | MySQL username |
| DB_PASSWORD | MySQL password |
| CLOUDINARY_CLOUD_NAME | Cloudinary cloud name |
| CLOUDINARY_KEY | Cloudinary API key |
| CLOUDINARY_SECRET | Cloudinary API secret |
| JWT_SECRET | JWT signing secret |
| JWT_EXPIRATION | JWT expiration duration |
| APP_OTP_EMAIL_ENABLED | Enable or disable email OTP |
| APP_OTP_EMAIL_FROM | Sender email address |
| SPRING_MAIL_USERNAME | SMTP username |
| SPRING_MAIL_PASSWORD | SMTP password |
| SPRING_MAIL_PROPERTIES_MAIL_SMTP_AUTH | SMTP authentication setting |
| SPRING_MAIL_PROPERTIES_MAIL_SMTP_STARTTLS_ENABLE | SMTP STARTTLS setting |

**Note:** Never commit actual credentials or secret keys to GitHub.

## 5. Run the Application

From the project root, run:

```bash
.\mvnw.cmd spring-boot:run
```

The application will start using the configuration in `application.properties`.

## 6. Run Tests

Execute the test suite using:

```bash
.\mvnw.cmd test
```

## 7. Configuration Notes

- Database configuration is maintained in `src/main/resources/application.properties`.
- MySQL is used as the primary database.
- Hibernate schema management currently uses `ddl-auto=update`.
- Cloudinary is used for image storage.
- JWT is used for authentication.
- Email OTP delivery can be controlled using `APP_OTP_EMAIL_ENABLED`.

**Development Status:** Configuration and setup instructions reflect the current project state and may be updated as development progresses.