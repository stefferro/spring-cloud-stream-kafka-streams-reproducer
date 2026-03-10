# Spring Cloud Stream — Kafka Streams Binder Reproducer

This is a reproducer project to demonstrate that provided StreamsBuilderFactoryBeanConfigurer bean is not used unless KafkaMetricsAutoConfiguration is excluded.

## Stack

| Composant | Version |
|---|---|
| Spring Boot | 4.0.3 |
| Spring Cloud | 2025.1.1 |

## Getting

### 1. Start Kafka (KRaft)

```bash
docker compose up -d
```

### 2. Start the application

```bash
mvn spring-boot:run
```

## Expected behavior

At the application start, the `KafkaStreamsCustomizer` should logs the state transitions such as follow but the logs do not appear.

```
[KafkaStreamsCustomizer] State transition: REBALANCING -> RUNNING
```

To fix this, we must exclude the `org.springframework.boot.kafka.autoconfigure.metrics.KafkaMetricsAutoConfiguration.class` autoconfiguration class (see `ReproducerApplication` class).




