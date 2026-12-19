# Security policy

## Project status

ShopSphere is a local learning application. There are no supported production releases. Do not run it on a public server, tunnel the development ports, or use real customer information or payment details.

## Current safeguards

- Database credentials come from environment variables; local configuration files are ignored by Git.
- Registration hashes passwords with BCrypt and rejects passwords over 72 UTF-8 bytes.
- The application binds to the loopback interface by default; CORS allows the local Vite origin.
- Raw /api/users routes are denied to prevent unauthenticated account listing and mutation.

## Known security gaps

The login endpoint validates credentials without issuing an authenticated session. Product/category mutation and order endpoints do not yet enforce authorization or order ownership. CSRF is disabled and order history is accessible by user ID. Concurrent stock updates, rate limiting, dependency review and secure deployment configuration also need work. Loopback binding is only a development precaution, not a substitute for authentication.

## Reporting

If GitHub private vulnerability reporting is available, use the repository Security tab to submit a private report. Otherwise, open a minimal issue asking for a private reporting channel without exploit details, credentials, or personal data. Include affected code/version, impact, and safe reproduction steps in the private follow-up. Do not test against other people's data or services.
