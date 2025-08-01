package com.example.worker.service;

import org.springframework.stereotype.Service;

import com.example.kafka.plugin.RealKafkaTemplate;

@Service
public class ProducerService {


    private final RealKafkaTemplate kafkaTemplate;

    public ProducerService(RealKafkaTemplate kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String topic, String message) {
        kafkaTemplate.send(topic, message);
    }
}
