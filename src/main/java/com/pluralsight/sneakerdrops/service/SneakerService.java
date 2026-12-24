package com.pluralsight.sneakerdrops.service;

import com.pluralsight.sneakerdrops.models.Sneaker;
import com.pluralsight.sneakerdrops.repository.SneakerRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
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

    // GET ONE SNEAKER
    public Sneaker getById(int id) {
        return sneakerRepository.findById(id).orElse(null);
    }

    // SEARCH SNEAKERS
    public List<Sneaker> search(
            String brand,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            Boolean limited
    ) {

        List<Sneaker> sneakers;

        if (brand == null) {
            sneakers = sneakerRepository.findAll();
        } else {
            sneakers = sneakerRepository.findByBrand(brand);
        }

        return sneakers.stream()
                .filter(sneaker ->
                        minPrice == null ||
                                sneaker.getPrice().compareTo(minPrice) >= 0
                )
                .filter(sneaker ->
                        maxPrice == null ||
                                sneaker.getPrice().compareTo(maxPrice) <= 0
                )
                .filter(sneaker ->
                        limited == null ||
                                sneaker.isLimitedEdition() == limited
                )
                .toList();
    }

    // CREATE SNEAKER
    public Sneaker create(Sneaker sneaker) {
        sneaker.setSneakerId(0);
        return sneakerRepository.save(sneaker);
    }

    // UPDATE SNEAKER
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

    // DELETE SNEAKER
    @Transactional
    public boolean delete(int id) {

        if (!sneakerRepository.existsById(id)) {
            return false;
        }

        sneakerRepository.deleteById(id);
        return true;
    }
}