package com.example.worker.config;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.kafka.plugin.RealKafkaTemplate;

@Configuration
//@EnableCustomKafka
public class InitConfig {

    @Bean
    public RealKafkaTemplate realKafkaTemplate(KafkaProducer<String, String> producer) {
        // You can configure the producer properties here if needed
        return new RealKafkaTemplate(producer);
    }
}
