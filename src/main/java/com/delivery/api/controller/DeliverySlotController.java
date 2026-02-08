package com.delivery.api.controller;

import com.delivery.api.dto.ApiResponse;
import com.delivery.api.dto.ReserveSlotRequest;
import com.delivery.api.model.DeliverySlot;
import com.delivery.api.service.DeliverySlotService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*") //Se agrega cors para pruebas con el front
@RestController
@RequestMapping("/api/slots")
public class DeliverySlotController {

    private final DeliverySlotService slotService;

    public DeliverySlotController(DeliverySlotService slotService) {
        this.slotService = slotService;
    }

    // GET /api/slots?zoneId=1
    @GetMapping
    public ResponseEntity<ApiResponse<List<DeliverySlot>>> getSlots(@RequestParam Long zoneId) {
        List<DeliverySlot> slots = slotService.getSlotsByZone(zoneId);

        return ResponseEntity.ok(new ApiResponse<>(true, slots, "Slots obtenidos correctamente"));
    }

    // POST /api/slots/reserve
    @PostMapping("/reserve")
    public ResponseEntity<ApiResponse<Void>> reserve(@RequestBody ReserveSlotRequest request) {
        slotService.reserveSlot(request.getSlotId());
        return ResponseEntity.ok(new ApiResponse<>(true, null, "Reserva realizada con éxito"));
    }
}
