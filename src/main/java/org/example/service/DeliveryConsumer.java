package org.example.service;

import org.example.dto.DeliveryResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class DeliveryConsumer {
    private final DeliveryService deliveryService;

    @Autowired
    public DeliveryConsumer(DeliveryService deliveryService) {
        this.deliveryService = deliveryService;
    }

    @KafkaListener(topics = "order-events", groupId = "delivery-service-group")
    public void consumeOrderEvent(DeliveryResponse deliveryResponse) {
        deliveryService.createDelivery(deliveryResponse);
    }
}
