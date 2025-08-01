package com.example.kafka.plugin;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.annotation.Configuration;
import java.lang.reflect.Method;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.beans.factory.annotation.Qualifier;
import java.util.Collections;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


@Configuration
public class CustomKafkaAutoConfig implements ApplicationContextAware {
    @Autowired(required = false)
    @Qualifier("kafkaConsumer")
    private KafkaConsumer<String, String> kafkaConsumer;

    private final ExecutorService executor = Executors.newCachedThreadPool();

    @Override
    public void setApplicationContext(ApplicationContext ctx) throws BeansException {
        String[] beanNames = ctx.getBeanDefinitionNames();
        for (String beanName : beanNames) {
            Object bean = ctx.getBean(beanName);
            for (Method method : bean.getClass().getDeclaredMethods()) {
                // Register consumer methods for real Kafka only
                if (method.isAnnotationPresent(CustomKafkaListener.class)) {
                    CustomKafkaListener ann = method.getAnnotation(CustomKafkaListener.class);
                    if (kafkaConsumer != null) {
                        executor.submit(() -> {
                            kafkaConsumer.subscribe(Collections.singletonList(ann.topic()));
                            while (true) {
                                ConsumerRecords<String, String> records = kafkaConsumer.poll(java.time.Duration.ofMillis(100));
                                for (ConsumerRecord<String, String> record : records) {
                                    try {
                                        method.setAccessible(true);
                                        Class<?>[] paramTypes = method.getParameterTypes();
                                        if (paramTypes.length == 1) {
                                            if (paramTypes[0].isAssignableFrom(ConsumerRecord.class)) {
                                                method.invoke(bean, record);
                                            } else {
                                                method.invoke(bean, record.value());
                                            }
                                        } else if (paramTypes.length == 2) {
                                            method.invoke(bean, record.key(), record.value());
                                        } else {
                                            throw new IllegalArgumentException("Unsupported listener method signature for " + method.getName());
                                        }
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                }
                            }
                        });
                    }
                }
                
                if (method.isAnnotationPresent(CustomKafkaProducerAnnotation.class)) {
                    CustomKafkaProducerAnnotation ann = method.getAnnotation(CustomKafkaProducerAnnotation.class);
                   
                }
            }
        }
    }
}
