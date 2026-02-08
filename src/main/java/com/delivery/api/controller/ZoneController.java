package com.delivery.api.controller;

import com.delivery.api.dto.ApiResponse;
import com.delivery.api.model.Zone;
import com.delivery.api.service.ZoneService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/zones")
@CrossOrigin(origins = "*")
public class ZoneController {

    private final ZoneService service;

    public ZoneController(ZoneService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Zone>>> getZones() {

        List<Zone> zones = service.getAllZones();

        return ResponseEntity.ok(
                new ApiResponse<>(true, zones, "Zonas obtenidas correctamente")
        );
    }
}
