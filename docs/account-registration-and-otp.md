# Account registration and email verification

## User flow

1. `POST /user/register` accepts a username, password, email, and optional authority (`USER` by default). Public registration cannot create `ADMIN` accounts. It creates an unverified account and sends a six-digit code by email.
2. `POST /user/verify` accepts the username and email code. A successful request marks the account verified and deletes the OTP challenge.
3. `POST /user/resendOTP` accepts the username and `EMAIL`. Resends are limited to once every 60 seconds; codes expire after 10 minutes.
4. `POST /user/login` works only after email verification and returns a JWT bearer token.

Example request bodies:

```json
POST /user/register?authority=USER
{
  "username": "alex",
  "password": "a-long-password",
  "email": "alex@example.com"
}

POST /user/verify
{
  "username": "alex",
  "emailOtp": "654321"
}

POST /user/resendOTP
{
  "username": "alex",
  "channel": "EMAIL"
}
```

Only email is used for verification. Phone numbers and SMS delivery are not part of the authentication flow.

## OTP behavior

- Codes are six digits, BCrypt-hashed before storage, expire after ten minutes, and allow five failed verification attempts.
- Resending rotates the code, resets its attempt count, and is limited by a 60-second cooldown.
- The challenge row is locked during resend and verification to prevent concurrent requests from bypassing these limits.

## Required configuration

Set these environment variables with a real SMTP account and a strong JWT secret:

```text
APP_OTP_EMAIL_ENABLED=true
APP_OTP_EMAIL_FROM=verified-sender@example.com
SPRING_MAIL_HOST=smtp.example.com
SPRING_MAIL_PORT=587
SPRING_MAIL_USERNAME=...
SPRING_MAIL_PASSWORD=...
JWT_SECRET=<at least 32 characters>
JWT_EXPIRATION=3600000
```

Keep SMTP and JWT secrets in environment or secret storage. When email delivery is disabled, registration returns an error instead of creating an unverified account.

## Authentication and authorization

`Config` permits only the registration, login, verify, and resend POST routes. All other routes require a valid JWT bearer token. Public registration rejects `ADMIN`; administrators must be provisioned through a trusted process. `BusinessUserDetailsService` disables accounts until email verification succeeds.

## Operational notes

- Hibernate `ddl-auto=update` is suitable for development. Use a reviewed migration for production schema changes.
- Email sending is synchronous with the request. Consider an outbox or queue if provider outages or delivery volume become a concern.
- Add request throttling at the edge for signup and resend endpoints.
