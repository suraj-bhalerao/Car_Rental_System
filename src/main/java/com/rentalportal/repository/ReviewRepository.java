package com.rentalportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rentalportal.model.Review;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    // Additional custom queries can be added here if needed
}
