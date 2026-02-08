package com.delivery.api.model;

import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.LocalDateTime;

@Entity
@Table(name = "delivery_slot")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DeliverySlot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "zone_id", nullable = false)
    private Long zoneId;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    private int capacity;
    private int reservedCount;

    private int cost;

    public boolean isAvailable() {
        return reservedCount < capacity;
    }
}
