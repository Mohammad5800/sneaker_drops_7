package com.pluralsight.sneakerdrops.service;

import com.pluralsight.sneakerdrops.models.Sneaker;
import com.pluralsight.sneakerdrops.repository.SneakerRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SneakerService {

    private final SneakerRepository sneakerRepository;

    public SneakerService(
            SneakerRepository sneakerRepository
    ) {
        this.sneakerRepository = sneakerRepository;
    }

    public List<Sneaker> getAll() {

        return sneakerRepository.findAll();
    }

    public Sneaker getById(int id) {

        return sneakerRepository
                .findById(id)
                .orElse(null);
    }
}