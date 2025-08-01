package com.example.worker.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.worker.service.ProducerService;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class Controller {

    private final ProducerService producerService;  

    public Controller(ProducerService producerService) {
        this.producerService = producerService;
    }

    @GetMapping("/hello")
    public ResponseEntity<?> hello(@RequestParam("m") String message) {
        producerService.sendMessage("test-topic", message);
        return new ResponseEntity<>(Map.of("message", "Message sent to Kafka topic"), HttpStatus.OK);
    }
    
}
