package com.example.kafka.plugin;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.concurrent.Future;

/**
 * Template for producing messages to a real Kafka broker using KafkaProducer.
 * Usage:
 * {@code
 * @Autowired
 * private RealKafkaTemplate kafkaTemplate;
 *
 * kafkaTemplate.send("topicName", "message");
 * }
 */
@Component
public class RealKafkaTemplate {
    private final KafkaProducer<String, String> producer;

    public RealKafkaTemplate(KafkaProducer<String, String> producer) {
        this.producer = producer;
    }

    /**
     * Send a message to the given topic using KafkaProducer.
     * @param topic the topic name
     * @param message the message to send
     * @return Future<RecordMetadata> for async result
     */
    public Future<RecordMetadata> send(String topic, String message) {
        ProducerRecord<String, String> record = new ProducerRecord<>(topic, message);
        return producer.send(record);
    }
}
