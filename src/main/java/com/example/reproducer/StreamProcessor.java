package com.example.reproducer;

import org.apache.kafka.streams.kstream.KStream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component
public class StreamProcessor {

    private static final Logger log = LoggerFactory.getLogger(StreamProcessor.class);

    @Bean
    public Function<KStream<String, String>, KStream<String, String>> process() {
        return input -> input
                .peek((key, value) -> log.info("Received message: key={}, value={}", key, value))
                .mapValues(value -> "[PROCESSED] " + value)
                .peek((key, value) -> log.info("Forwarding message: key={}, value={}", key, value));
    }

}
