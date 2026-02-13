package com.uber.booking.services;
import com.uber.booking.repositories.DriverRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uber.booking.dto.DriverDto;
import com.uber.booking.dto.RiderDto;
import com.uber.booking.entity.Driver;
import com.uber.booking.entity.Rider;
import com.uber.booking.exception.ResourceAlreadyExistHandler;
import com.uber.booking.exception.ResourceNotFoundExceptionHandler;

@Service
public class DriverService {

	@Autowired
    private DriverRepo driverRepo;

    
public String driverRegistration(DriverDto driverDto) {
		
		if (driverRepo.existsByPhoneIgnoreCase(driverDto.getPhone())) {
		    throw new ResourceAlreadyExistHandler("Driver already exists!");
		}
		Driver driver = new Driver();
		
		driver.setName(driverDto.getName());
		driver.setPhone(driverDto.getPhone());
		driver.setVehicleNumber(driverDto.getVehicleNumber());
		driver.setAvailability(driverDto.getAvailability());
		driver.setCurrentLocation(driverDto.getCurrentLocation());
		Driver savedDriver = driverRepo.save(driver);

		return "Your Driver is Created and Id: " + savedDriver.getId();
		
	}
	// Update Availability
	public Driver updateAvailability(Long id, String availability) {
	
	    Driver driver = driverRepo.findById(id)
	            .orElseThrow(() -> new ResourceNotFoundExceptionHandler("Driver not found"));
	
	    driver.setAvailability(availability);
	    return driverRepo.save(driver);
	}

	 // Fetch Driver
    public Driver getDriver(Long id) {
        return driverRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundExceptionHandler("Driver not found"));
    }
    

    // Delete Driver
    public void deleteDriver(Long id) {
    	
    	driverRepo.findById(id)
        .orElseThrow(() -> new ResourceNotFoundExceptionHandler("Driver not found"));
    	
        driverRepo.deleteById(id);
    }
}
