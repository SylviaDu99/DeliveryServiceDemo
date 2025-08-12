package org.example.service;

import org.example.event.LocationEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {
    private final KafkaTemplate<String, LocationEvent> kafkaTemplate;

    @Autowired
    public KafkaProducerService(KafkaTemplate<String, LocationEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendLocation(String topic, LocationEvent locationEvent) {
        kafkaTemplate.send(topic, String.valueOf(locationEvent.getOrderId()), locationEvent);
    }
}
