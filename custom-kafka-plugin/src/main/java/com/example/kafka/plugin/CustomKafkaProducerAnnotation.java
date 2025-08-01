package com.example.kafka.plugin;

import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface CustomKafkaProducerAnnotation {
    String topic();
}
