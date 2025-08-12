package org.example.event;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LocationEvent {
    private Integer deliveryPersonId;
    private Integer orderId;
    private double latitude;
    private double longitude;
    private String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
}
