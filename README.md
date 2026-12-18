# RoomBook API

API for room booking management. Built with Spring Boot and Maven.

## Building

```bash
mvn clean verify
```

## Running

```bash
mvn spring-boot:run
```

The API will be available at `http://localhost:8080`

## Health Check

```bash
curl http://localhost:8080/api/reservations/health
```
