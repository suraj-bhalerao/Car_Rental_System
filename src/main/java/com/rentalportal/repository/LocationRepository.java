package com.rentalportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rentalportal.model.Location;

@Repository
public interface LocationRepository extends JpaRepository<Location, Long> {
    // Additional custom queries can be added here if needed
}
