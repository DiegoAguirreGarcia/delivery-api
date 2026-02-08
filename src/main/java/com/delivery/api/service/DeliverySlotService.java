package com.delivery.api.service;

import com.delivery.api.model.DeliverySlot;
import com.delivery.api.repository.DeliverySlotRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DeliverySlotService {

    private final DeliverySlotRepository slotRepository;

    public DeliverySlotService(DeliverySlotRepository slotRepository) {
        this.slotRepository = slotRepository;
    }

    public List<DeliverySlot> getSlotsByZone(Long zoneId) {
        return slotRepository.findByZoneId(zoneId);
    }

    @Transactional
    public DeliverySlot reserveSlot(Long slotId) {
        DeliverySlot slot = slotRepository.findById(slotId)
                .orElseThrow(() -> new RuntimeException("Slot no encontrado"));

        if (!slot.isAvailable()) {
            throw new RuntimeException("El horario seleccionado ya no está disponible");
        }

        slot.setReservedCount(slot.getReservedCount() + 1);

        return slotRepository.save(slot);
    }
}
