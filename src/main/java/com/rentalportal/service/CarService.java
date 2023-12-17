package com.rentalportal.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rentalportal.model.Car;
import com.rentalportal.repository.CarRepository;

@Service
public class CarService {

	private final CarRepository carRepository;

	@Autowired
	public CarService(CarRepository carRepository) {
		this.carRepository = carRepository;
	}

	public List<Car> getAllCars() {
		return carRepository.findAll();
	}

	public Car getCarById(Long id) {
		Optional<Car> optionalCar = carRepository.findById(id);
		return optionalCar.orElse(null);
	}

	public Car createCar(Car car) {
		return carRepository.save(car);
	}

	public Car updateCar(Long id, Car updatedCar) {
		Optional<Car> optionalCar = carRepository.findById(id);
		if (optionalCar.isPresent()) {
			Car existingCar = optionalCar.get();
			existingCar.setModel(updatedCar.getModel());
			return carRepository.save(existingCar);
		}
		return null;
	}

	public void deleteCar(Long id) {
		carRepository.deleteById(id);
	}
}
