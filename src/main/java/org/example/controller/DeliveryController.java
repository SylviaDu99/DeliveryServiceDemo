package org.example.controller;

import org.example.domain.Delivery;
import org.example.domain.DeliveryStatus;
import org.example.dto.DeliveryResponse;
import org.example.event.LocationEvent;
import org.example.service.DeliveryService;
import org.example.service.KafkaProducerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/deliveries")
public class DeliveryController {
    private final DeliveryService deliveryService;
    private final KafkaProducerService producer;

    @Autowired
    public DeliveryController(DeliveryService deliveryService, KafkaProducerService producer) {
        this.deliveryService = deliveryService;
        this.producer = producer;
    }

    @GetMapping("/{deliveryId}")
    public ResponseEntity<Delivery> getDeliveryById(@PathVariable Integer deliveryId) {
        Delivery delivery = deliveryService.getDeliveryById(deliveryId);
        if (delivery == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(delivery);
    }

    @PostMapping
    public ResponseEntity<Delivery> createDelivery(@RequestParam @Valid DeliveryResponse delivery, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest().body(null);
        }
        Delivery createdDelivery = deliveryService.createDelivery(delivery);
        return ResponseEntity.status(201).body(createdDelivery);
    }

    @PutMapping("/{deliveryId}")
    public ResponseEntity<Delivery> updateDeliveryStatus(@PathVariable Integer deliveryId, @RequestParam DeliveryStatus status) {
        Delivery updatedDelivery = deliveryService.updateDeliveryStatus(deliveryId, status);
        if (updatedDelivery == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedDelivery);
    }

    @DeleteMapping("/{deliveryId}")
    public ResponseEntity<Void> deleteDelivery(@PathVariable Integer deliveryId) {
        deliveryService.deleteDelivery(deliveryId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/update")
    public void updateLocation(@RequestBody LocationEvent event) {
        producer.sendLocation("location-update", event);
    }
}
