package com.delivery.api.service;

import com.delivery.api.model.Zone;
import com.delivery.api.repository.ZoneRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ZoneService {

    private final ZoneRepository repository;

    public ZoneService(ZoneRepository repository) {
        this.repository = repository;
    }

    public List<Zone> getAllZones() {
        return repository.findAll();
    }
}
