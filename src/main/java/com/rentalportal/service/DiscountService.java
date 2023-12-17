package com.rentalportal.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rentalportal.model.Discount;
import com.rentalportal.repository.DiscountRepository;

@Service
public class DiscountService {

	private final DiscountRepository discountRepository;

	@Autowired
	public DiscountService(DiscountRepository discountRepository) {
		this.discountRepository = discountRepository;
	}

	public List<Discount> getAllDiscounts() {
		return discountRepository.findAll();
	}

	public Discount getDiscountById(Long id) {
		Optional<Discount> optionalDiscount = discountRepository.findById(id);
		return optionalDiscount.orElse(null);
	}

	public Discount createDiscount(Discount discount) {
		return discountRepository.save(discount);
	}

	public Discount updateDiscount(Long id, Discount updatedDiscount) {
		Optional<Discount> optionalDiscount = discountRepository.findById(id);
		if (optionalDiscount.isPresent()) {
			Discount existingDiscount = optionalDiscount.get();
			// Update fields based on your requirements
			existingDiscount.setCode(updatedDiscount.getCode());
			existingDiscount.setPercentage(updatedDiscount.getPercentage());
			// Update other fields as needed
			return discountRepository.save(existingDiscount);
		}
		return null; // Discount with the given id not found
	}

	public void deleteDiscount(Long id) {
		discountRepository.deleteById(id);
	}
}
