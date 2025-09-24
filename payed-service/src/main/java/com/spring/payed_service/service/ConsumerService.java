package com.spring.payed_service.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Service;

@Service
public class ConsumerService {

    @KafkaListener(topics = "${kafka.topic}")
    public void consume(Message<String> order) {
        System.out.println("Payed Success With order price " + order.getPayload());
    }
}
