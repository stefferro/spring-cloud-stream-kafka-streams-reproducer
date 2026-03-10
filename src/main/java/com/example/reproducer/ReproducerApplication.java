package com.example.reproducer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication //(exclude = org.springframework.boot.kafka.autoconfigure.metrics.KafkaMetricsAutoConfiguration.class)
public class ReproducerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ReproducerApplication.class, args);
    }

}
