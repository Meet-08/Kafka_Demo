# Kafka Demo - Publisher & Subscriber Microservices

This project demonstrates a simple Kafka-based microservices architecture with a Publisher and Subscriber application using Spring Boot and Apache Kafka.

## Project Structure

- **Publisher**: Produces messages to Kafka topics
- **Subscriber**: Consumes messages from Kafka topics

## Prerequisites

- Java 17 or higher
- Docker and Docker Compose
- Gradle

## Running Kafka Server with Docker

> **Note**: These methods use **KRaft mode** (Kafka without ZooKeeper), which is the modern and recommended approach. ZooKeeper is deprecated as of Kafka 3.x.

### Option 1: Using Docker Command (Single Container)

**Start Kafka in KRaft Mode:**

```bash
docker run -d --name kafka -p 9092:9092 apache/kafka:latest
```

**Or with custom configuration:**

```bash
docker run -d --name kafka -p 9092:9092 `
  apache/kafka:latest
```

**Stop and Remove Container:**

```bash
docker stop kafka
docker rm kafka
```

### Option 2: Using Bitnami Kafka (Alternative)

```bash
docker run -d --name kafka -p 9092:9092 `
  bitnami/kafka:latest
```

**Stop and Remove Container:**

```bash
docker stop kafka
docker rm kafka
```

## Building the Applications

### Publisher

```bash
cd Publisher
./gradlew build
```

### Subscriber

```bash
cd subscriber
./gradlew build
```

## Running the Applications

### Start Publisher

```bash
cd Publisher
./gradlew bootRun
```

### Start Subscriber

```bash
cd subscriber
./gradlew bootRun
```

## Testing

Once both applications are running, you can send messages through the Publisher API and see them being consumed by the Subscriber.

## Official Resources

- **Apache Kafka Official Website**: [https://kafka.apache.org/](https://kafka.apache.org/)
- **Apache Kafka Documentation**: [https://kafka.apache.org/documentation/](https://kafka.apache.org/documentation/)
- **Apache Kafka Quickstart**: [https://kafka.apache.org/quickstart](https://kafka.apache.org/quickstart)
- **Confluent Platform**: [https://www.confluent.io/](https://www.confluent.io/)
- **Spring for Apache Kafka**: [https://spring.io/projects/spring-kafka](https://spring.io/projects/spring-kafka)
