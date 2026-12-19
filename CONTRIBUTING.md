# Contributing to ShopSphere

ShopSphere is an early-stage Java/React learning project. Suggestions and small, well-tested improvements are welcome. No service-level commitments or production deployment are implied.

## Local setup

Use Java 17+, a locally running MySQL instance, Node.js 20.19+ or 22.12+ and npm. Follow the README to start the API and frontend. For tests, create a separate database:

```sql
CREATE DATABASE shopsphere_test;
```

```sh
export DB_URL=jdbc:mysql://localhost:3306/shopsphere_test
export DB_USERNAME=your_local_db_user
export DB_PASSWORD=your_local_db_password
./mvnw test
cd frontend && npm install && npm run build
```

Use fictional data. Do not commit credentials, environment files, build output, or personal information.

## Submit a change

1. Check existing issues and discuss larger changes before implementing them.
2. Fork the repository, create a focused branch and describe the problem.
3. Keep controller, service and repository responsibilities separate.
4. Add tests for behavior changes, run the checks above, and report which checks passed or could not run.
5. Open a pull request with reproduction steps, the change summary and relevant screenshots for UI changes. Be honest about AI-assisted work.
6. Confirm that you have permission to contribute the submitted code under the project's license.

Please keep discussions respectful and constructive. Do not post vulnerability details or real customer data publicly; see SECURITY.md.
