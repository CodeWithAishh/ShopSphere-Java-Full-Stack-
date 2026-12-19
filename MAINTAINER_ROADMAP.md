# ShopSphere project roadmap

Current state: early-stage portfolio and learning project. The repository does not claim production use, active external contributors, completed deployment, or verified adoption.

## Priorities

1. Implement a session or token-based login, authenticate protected operations, and enforce ownership on order history. Add tests that user A cannot read or create orders for user B.
2. Separate catalogue administration from customer access. Implement role-based authorization before enabling public access.
3. Replace floating-point monetary values with BigDecimal and test rounding, stock consistency and concurrent order placement.
4. Pin frontend dependencies, commit a lockfile after a successful installation and review dependency alerts. Verify CI passes.
5. Document how to run a complete local demo with fictional catalogue data and capture genuine screenshots after the UI and API are verified.

Report issues, test failures and reproducible observations honestly. Update this roadmap as work is completed.
