# Fintech Payments Enterprise Starter

Sistema Java fintech com Spring Boot, Clean Architecture, DDD, SOLID, PostgreSQL, Redis, RabbitMQ, JWT, Flyway, Swagger, ledger double-entry e idempotência.

## Executar

```bash
docker compose up --build
```

Swagger: http://localhost:8080/swagger-ui/index.html
RabbitMQ: http://localhost:15672 user/pass guest.

Usuários seed:
- payer@test.com / 123456
- receiver@test.com / 123456

Fluxo: login, criar conta, depositar, transferir, consultar ledger.
