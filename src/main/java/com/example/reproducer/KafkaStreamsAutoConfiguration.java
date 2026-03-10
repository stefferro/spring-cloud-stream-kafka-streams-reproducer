package com.example.reproducer;

import org.apache.kafka.streams.errors.StreamsUncaughtExceptionHandler.StreamThreadExceptionResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.StreamsBuilderFactoryBeanConfigurer;
import org.springframework.kafka.config.KafkaStreamsCustomizer;

@Configuration
public class KafkaStreamsAutoConfiguration {

    private static final Logger log = LoggerFactory.getLogger(KafkaStreamsAutoConfiguration.class);

    @Bean
    public StreamsBuilderFactoryBeanConfigurer streamsBuilderFactoryBeanConfigurer() {
        return factoryBean -> factoryBean.setKafkaStreamsCustomizer(kafkaStreamsCustomizer());
    }

    private KafkaStreamsCustomizer kafkaStreamsCustomizer() {
        return kafkaStreams -> {
            kafkaStreams.setStateListener((newState, oldState) ->
                    log.info("[KafkaStreamsCustomizer] State transition: {} -> {}", oldState, newState));

            kafkaStreams.setUncaughtExceptionHandler(exception -> {
                log.error("[KafkaStreamsCustomizer] Uncaught exception in Kafka Streams thread", exception);
                return StreamThreadExceptionResponse.REPLACE_THREAD;
            });
        };
    }
}
