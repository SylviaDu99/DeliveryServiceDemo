package org.example.domain;

import lombok.*;
import javax.persistence.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Delivery {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer deliveryId;
    private Integer deliveryPersonId;
    private Integer orderId;
    private String customerName;
    private String customerPhone;
    private String deliveryAddress;

    @Enumerated(EnumType.STRING)
    private DeliveryStatus status;

    // placeholder, in minutes
    // in reality, this would be calculated based on distance and traffic
    private int estimatedDeliveryTime;
}
