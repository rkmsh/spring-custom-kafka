package com.example.kafka.plugin;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import java.time.Duration;
import java.util.Collections;
import java.util.Properties;
import java.util.function.Consumer;


public class CustomKafkaClient {
    private final KafkaProducer<String, String> producer;
    private final KafkaConsumer<String, String> consumer;

    public CustomKafkaClient(Properties producerProps, Properties consumerProps) {
        this.producer = new KafkaProducer<>(producerProps);
        this.consumer = new KafkaConsumer<>(consumerProps);
    }

  
    public void send(String topic, String message) {
        producer.send(new ProducerRecord<>(topic, message));
    }

   
    public void subscribe(String topic, Consumer<String> messageHandler) {
        consumer.subscribe(Collections.singletonList(topic));
        new Thread(() -> {
            while (true) {
                ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(100));
                for (ConsumerRecord<String, String> record : records) {
                    messageHandler.accept(record.value());
                }
            }
        }).start();
    }

  
    public void close() {
        producer.close();
        consumer.close();
    }
}
