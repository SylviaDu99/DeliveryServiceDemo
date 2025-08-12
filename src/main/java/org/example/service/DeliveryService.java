package org.example.service;

import org.example.domain.Delivery;
import org.example.domain.DeliveryStatus;
import org.example.dto.DeliveryResponse;
import org.example.repository.DeliveryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.example.util.DeliveryUtil;

@Service
public class DeliveryService {
    private final DeliveryRepository deliveryRepository;

    @Autowired
    public DeliveryService(DeliveryRepository deliveryRepository) {
        this.deliveryRepository = deliveryRepository;
    }

    public Delivery createDelivery(DeliveryResponse deliveryResponse) {
        Delivery delivery = new Delivery();
        delivery.setOrderId(deliveryResponse.getOrderId());
        delivery.setCustomerName(deliveryResponse.getCustomerName());
        delivery.setCustomerPhone(deliveryResponse.getCustomerPhone());
        String address = deliveryResponse.getDeliveryAddress();
        delivery.setDeliveryAddress(address);
        int estimatedTime = DeliveryUtil.calculateEstimatedDeliveryTime(address);
        delivery.setEstimatedDeliveryTime(estimatedTime);
        delivery.setStatus(DeliveryStatus.IN_PROGRESS);
        return deliveryRepository.save(delivery);
    }

    public Delivery getDeliveryById(Integer deliveryId) {
        return deliveryRepository.findById(deliveryId).orElse(null);
    }

    public Delivery updateDeliveryStatus(Integer deliveryId, DeliveryStatus status) {
        Delivery delivery = getDeliveryById(deliveryId);
        if (delivery != null) {
            delivery.setStatus(status);
            return deliveryRepository.save(delivery);
        }
        return null;
    }

    // normally, we do not want to delete deliveries
    // only for testing or cleanup purposes
    public void deleteDelivery(Integer deliveryId) {
        deliveryRepository.deleteById(deliveryId);
    }
}
