package com.example.kafka.plugin;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Properties;
import java.util.concurrent.Future;

/**
 * Configures Kafka client bootstrap properties for connecting to a real Kafka cluster.
 * Reads configuration from application.properties or environment variables.
 */
@Configuration
public class CustomKafkaBootstrapConfigurer {
    @Value("${custom.kafka.bootstrap-servers:localhost:9092}")
    private String bootstrapServers;

    @Bean
    public KafkaProducer<String, String> kafkaProducer() {
        Properties props = new Properties();
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, "org.apache.kafka.common.serialization.StringSerializer");
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, "org.apache.kafka.common.serialization.StringSerializer");
        return new KafkaProducer<>(props);
    }

    /**
     * Utility method to send a message to Kafka (for demonstration).
     */
    public Future<RecordMetadata> sendToKafka(String topic, String message) {
        KafkaProducer<String, String> producer = kafkaProducer();
        ProducerRecord<String, String> record = new ProducerRecord<>(topic, message);
        return producer.send(record);
    }
}
