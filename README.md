# Spring Boot Kafka — Asynchronous Communication

## Project Overview

This project demonstrates asynchronous, event-driven communication using Spring Boot and Apache Kafka. It simulates an order management system in which orders are published through a REST API and processed independently by multiple consumers.

## Technologies Used

- Java 17
- Spring Boot
- Spring Kafka
- Apache Kafka
- ZooKeeper
- Docker
- Maven
- Lombok
- Jackson
- Postman

## Architecture

```text
REST Client (Postman)
        |
        v
CommandeController
        |
        v
CommandeProducer
        |
        v
Apache Kafka (Topic: commandes)
        |
        +---------------------------+
        |                           |
   stock-group                  mail-group
        |                           |
   +----+----+                      |
   |         |                      |
Stock 1    Stock 2             MailConsumer
```

## Key Features

- Asynchronous message production and consumption.
- REST API for order submission.
- JSON serialization and deserialization.
- Automatic Kafka topic creation.
- Three partitions with a replication factor of one.
- Publish/Subscribe communication.
- Consumer Groups and Load Balancing.
- Consumer offset and lag monitoring.

## Getting Started

### 1. Create the Docker network

```bash
docker network create kafka-tp-network
```

### 2. Start ZooKeeper

```bash
docker run -d --name zookeeper --network kafka-tp-network -p 2181:2181 -e ZOOKEEPER_CLIENT_PORT=2181 confluentinc/cp-zookeeper:7.5.0
```

### 3. Start Kafka

```bash
docker run -d --name kafka --network kafka-tp-network -p 9093:9093 -e KAFKA_BROKER_ID=1 -e KAFKA_ZOOKEEPER_CONNECT=zookeeper:2181 -e KAFKA_LISTENERS=PLAINTEXT://0.0.0.0:9093 -e KAFKA_ADVERTISED_LISTENERS=PLAINTEXT://localhost:9093 -e KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR=1 confluentinc/cp-kafka:7.5.0
```

### 4. Run the Spring Boot application

```powershell
.\mvnw.cmd spring-boot:run
```

## API Testing

**Endpoint:** `POST http://localhost:8081/commandes`

**Request body:**

```json
{
    "id": "1",
    "produit": "PC Portable",
    "quantite": 10
}
```

**Expected response:** HTTP 200 — Commande envoyée.

## Kafka Monitoring

Inspect topic partitions:

```bash
docker exec kafka kafka-topics --bootstrap-server localhost:9093 --describe --topic commandes
```

Inspect consumer groups:

```bash
docker exec kafka kafka-consumer-groups --bootstrap-server localhost:9093 --describe --group stock-group
```

## Results

The project successfully demonstrates message distribution across consumers within the same group and independent message consumption across different groups.

Stock processing and email notifications are simulated through application logs.

## Author

Hiba Elhammouchi — Computer Engineering Student.