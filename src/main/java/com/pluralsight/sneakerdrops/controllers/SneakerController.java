package com.pluralsight.sneakerdrops.controllers;

import com.pluralsight.sneakerdrops.models.Sneaker;
import com.pluralsight.sneakerdrops.service.SneakerService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/sneakers")
@CrossOrigin
public class SneakerController {

    private final SneakerService sneakerService;

    public SneakerController(SneakerService sneakerService) {
        this.sneakerService = sneakerService;
    }

    // GET ALL OR SEARCH SNEAKERS
    @GetMapping
    public List<Sneaker> getAll(
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) Boolean limited
    ) {
        return sneakerService.search(
                brand,
                minPrice,
                maxPrice,
                limited
        );
    }

    // GET ONE SNEAKER BY ID
    @GetMapping("/{id}")
    public Sneaker getById(@PathVariable int id) {

        if (id <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Sneaker ID must be greater than zero: " + id
            );
        }

        Sneaker sneaker = sneakerService.getById(id);

        if (sneaker == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No sneaker with id " + id
            );
        }

        return sneaker;
    }

    // CREATE A NEW SNEAKER
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Sneaker create(@RequestBody Sneaker sneaker) {
        return sneakerService.create(sneaker);
    }

    // UPDATE AN EXISTING SNEAKER
    @PutMapping("/{id}")
    public Sneaker update(
            @PathVariable int id,
            @RequestBody Sneaker sneaker
    ) {

        if (id <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Sneaker ID must be greater than zero: " + id
            );
        }

        Sneaker updatedSneaker =
                sneakerService.update(id, sneaker);

        if (updatedSneaker == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No sneaker with id " + id
            );
        }

        return updatedSneaker;
    }

    // DELETE A SNEAKER
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {

        if (id <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Sneaker ID must be greater than zero: " + id
            );
        }

        boolean deleted = sneakerService.delete(id);

        if (!deleted) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No sneaker with id " + id
            );
        }
    }
}