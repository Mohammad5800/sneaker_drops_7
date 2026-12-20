package com.pluralsight.sneakerdrops.service;

import com.pluralsight.sneakerdrops.models.Sneaker;
import com.pluralsight.sneakerdrops.repository.SneakerRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SneakerService {

    private final SneakerRepository sneakerRepository;

    public SneakerService(SneakerRepository sneakerRepository) {
        this.sneakerRepository = sneakerRepository;
    }

    // GET ALL SNEAKERS
    public List<Sneaker> getAll() {
        return sneakerRepository.findAll();
    }

    // GET ONE SNEAKER BY ID
    public Sneaker getById(int id) {
        return sneakerRepository.findById(id).orElse(null);
    }

    // TASK 1: CREATE A NEW SNEAKER
    public Sneaker create(Sneaker sneaker) {

        // Always generate a new ID.
        sneaker.setSneakerId(0);

        return sneakerRepository.save(sneaker);
    }

    // TASK 3: UPDATE AN EXISTING SNEAKER
    @Transactional
    public Sneaker update(int id, Sneaker sneaker) {

        Sneaker existingSneaker =
                sneakerRepository.findById(id).orElse(null);

        if (existingSneaker == null) {
            return null;
        }

        existingSneaker.setBrand(sneaker.getBrand());
        existingSneaker.setModel(sneaker.getModel());
        existingSneaker.setPrice(sneaker.getPrice());
        existingSneaker.setReleaseYear(sneaker.getReleaseYear());
        existingSneaker.setLimitedEdition(sneaker.isLimitedEdition());

        return sneakerRepository.save(existingSneaker);
    }

    // TASK 5: DELETE A SNEAKER
    @Transactional
    public boolean delete(int id) {

        if (!sneakerRepository.existsById(id)) {
            return false;
        }

        sneakerRepository.deleteById(id);

        return true;
    }
}