package com.delivery.api.config;

import com.delivery.api.model.DeliverySlot;
import com.delivery.api.model.Zone;
import com.delivery.api.repository.DeliverySlotRepository;
import com.delivery.api.repository.ZoneRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedZonesAndSlots(
            ZoneRepository zoneRepository,
            DeliverySlotRepository slotRepository
    ) {
        return args -> {

            slotRepository.deleteAll();
            zoneRepository.deleteAll();

            Zone zone1 = zoneRepository.save(
                    Zone.builder().name("Santiago Centro").build()
            );

            Zone zone2 = zoneRepository.save(
                    Zone.builder().name("Providencia").build()
            );

            Zone zone3 = zoneRepository.save(
                    Zone.builder().name("Las Condes").build()
            );

            slotRepository.saveAll(List.of(
                    createSlot(zone1.getId(), LocalDate.now().plusDays(1), "09:00", "11:00", 5, 2000),
                    createSlot(zone1.getId(), LocalDate.now().plusDays(1), "11:00", "13:00", 5, 2500),

                    createSlot(zone2.getId(), LocalDate.now().plusDays(2), "10:00", "12:00", 4, 3000),
                    createSlot(zone3.getId(), LocalDate.now().plusDays(3), "14:00", "16:00", 3, 4000)
            ));
        };
    }

    private DeliverySlot createSlot(
            Long zoneId,
            LocalDate date,
            String start,
            String end,
            int capacity,
            int cost
    ) {
        return DeliverySlot.builder()
                .zoneId(zoneId)
                .startTime(LocalDateTime.of(date, LocalTime.parse(start)))
                .endTime(LocalDateTime.of(date, LocalTime.parse(end)))
                .capacity(capacity)
                .reservedCount(0)
                .cost(cost)
                .build();
    }
}
