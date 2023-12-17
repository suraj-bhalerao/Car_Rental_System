package com.rentalportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rentalportal.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
	// Additional custom queries can be added here if needed
}
