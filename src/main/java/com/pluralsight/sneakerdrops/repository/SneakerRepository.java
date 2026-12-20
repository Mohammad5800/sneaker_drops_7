package com.pluralsight.sneakerdrops.repository;

import com.pluralsight.sneakerdrops.models.Sneaker;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SneakerRepository
        extends JpaRepository<Sneaker, Integer> {

}