# Microservices Banking System with Message Broker

A distributed banking system built with two Spring Boot microservices communicating over **Apache Kafka**. The project demonstrates both asynchronous event streaming (fire-and-forget) and the **Request-Reply** pattern over a message broker.

## System Architecture

The system consists of two independent services:

1. **`bank-service` (Core Banking Service):**
   * Manages user accounts and processes transactions (deposits, withdrawals, transfers).
   * Stores balances and executes all internal operations in the base currency (RUB).
   * Consumes currency exchange rate updates from Kafka and caches the latest rates.
   * Exposes an API to query account balances in a target foreign currency (e.g., USD, EUR) using the latest exchange rate.
2. **`rates-service` (Exchange Rates Service):**
   * Generates and simulates currency rate updates with configurable intervals and fluctuation ranges.
   * Asynchronously publishes rate updates to a Kafka topic.
   * Handles point-to-point Request-Reply queries from `bank-service` when a requested rate is missing from the cache.

## Tech Stack

* **Java 17+ / Spring Boot**
* **Message Broker:** Apache Kafka (`KafkaTemplate`, `ReplyingKafkaTemplate`, `@KafkaListener`)
* **Database:** PostgreSQL
* **Build & Infrastructure:** Gradle, Docker Compose

## Getting Started

### Prerequisites
* Java 17+
* Gradle
* A running Apache Kafka instance (Docker Compose is recommended)

### 1. Start Infrastructure (Docker)
```bash
docker-compose up -d
```

### 2. Run the Services
Start the exchange rates service:
```bash
./gradlew :rates-service:bootRun
```

Start the core banking service:
```bash
./gradlew :bank-service:bootRun
```

## API Example (`bank-service`)

Get an account balance converted to a foreign currency:
```http
GET /accounts/{id}/balance?currency=USD
```
