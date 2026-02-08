package com.delivery.api.repository;

import com.delivery.api.model.DeliverySlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import jakarta.persistence.LockModeType;
import java.util.List;
import java.util.Optional;

public interface DeliverySlotRepository extends JpaRepository<DeliverySlot, Long> {

    List<DeliverySlot> findByZoneId(Long zoneId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Override
    Optional<DeliverySlot> findById(Long id);
}
