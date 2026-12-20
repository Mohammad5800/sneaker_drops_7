package com.pluralsight.sneakerdrops.controllers;

import com.pluralsight.sneakerdrops.models.Sneaker;
import com.pluralsight.sneakerdrops.service.SneakerService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/sneakers")
public class SneakerController {

    private final SneakerService sneakerService;

    public SneakerController(
            SneakerService sneakerService
    ) {
        this.sneakerService = sneakerService;
    }

    @GetMapping
    public List<Sneaker> getAll() {

        return sneakerService.getAll();
    }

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
}