package com.example.worker.service;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.stereotype.Service;

import com.example.kafka.plugin.CustomKafkaListener;

@Service
public class ListenerService {

    @CustomKafkaListener(topic = "test-topic")
    public void onMessage(ConsumerRecord<String, String> record) {
        // Logic to handle the incoming message
        System.out.println("Received message from topic " + record.topic() + ": " + record.value());
    }
}
