package com.rentalportal.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rentalportal.model.Location;
import com.rentalportal.repository.LocationRepository;

@Service
public class LocationService {

    private final LocationRepository locationRepository;

    @Autowired
    public LocationService(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    public List<Location> getAllLocations() {
        return locationRepository.findAll();
    }

    public Location getLocationById(Long id) {
        Optional<Location> optionalLocation = locationRepository.findById(id);
        return optionalLocation.orElse(null);
    }

    public Location createLocation(Location location) {
        return locationRepository.save(location);
    }

    public Location updateLocation(Long id, Location updatedLocation) {
        Optional<Location> optionalLocation = locationRepository.findById(id);
        if (optionalLocation.isPresent()) {
            Location existingLocation = optionalLocation.get();
            // Update fields based on your requirements
//            existingLocation.setCity(updatedLocation.getCity());
//            existingLocation.setCountry(updatedLocation.getCountry());
            // Update other fields as needed
            return locationRepository.save(existingLocation);
        }
        return null; // Location with the given id not found
    }

    public void deleteLocation(Long id) {
        locationRepository.deleteById(id);
    }
}
