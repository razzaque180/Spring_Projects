package com.uber.booking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.uber.booking.dto.DriverDto;
import com.uber.booking.entity.Driver;
import com.uber.booking.services.DriverService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/uber/drivers")
public class DriverController {

	@Autowired
	 DriverService driverService;
	// Register Driver
		@PostMapping("/registerDriver")
		public ResponseEntity<String> riderRegistration(@Valid @RequestBody DriverDto driverDto) {
			
		 String driverRegistration = driverService.driverRegistration(driverDto);
			
			return ResponseEntity.status(HttpStatus.CREATED).body(driverRegistration);
			
		}

		 // Update Availability
	    @PutMapping("/{id}/available")
	    public ResponseEntity<Driver> updateAvailability(@PathVariable Long id,@Valid @RequestParam String available) {

	    	Driver updateAvailability = driverService.updateAvailability(id, available);
	    	
	        return ResponseEntity.status(HttpStatus.OK).body(updateAvailability);
	    }
		
	    // Fetch Driver Details
	    @GetMapping("/fetchDriver/{id}")
	    public ResponseEntity<Driver> getDriver(@PathVariable Long id) {
	    	
	    	 Driver driver = driverService.getDriver(id);
	        return ResponseEntity.ok(driver);
	    }
	    
		// Delete Driver
	    @DeleteMapping("/deleteDriver/{id}")
	    public ResponseEntity<String> deleteDriver(@PathVariable Long id) {

	        driverService.deleteDriver(id);
	        return ResponseEntity.ok("Driver deleted successfully");
	    }
	    
}
