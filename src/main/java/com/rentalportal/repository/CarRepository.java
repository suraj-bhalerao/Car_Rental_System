package com.rentalportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rentalportal.model.Car;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {
    // Additional custom queries can be added here if needed
}
