package com.example.kafka.plugin;

import org.springframework.context.annotation.Import;
import java.lang.annotation.*;

/**
 * Enables custom Kafka auto-configuration. Add this annotation to your Spring Boot application's main class.
 * Example:
 * {@code
 * @EnableCustomKafka
 * @SpringBootApplication
 * public class MyApp { ... }
 * }
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import({CustomKafkaAutoConfig.class, CustomKafkaBootstrapConfigurer.class, CustomKafkaConsumerConfigurer.class})
public @interface EnableCustomKafka {
}
