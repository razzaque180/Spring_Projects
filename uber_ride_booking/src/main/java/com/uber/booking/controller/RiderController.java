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
import org.springframework.web.bind.annotation.RestController;

import com.uber.booking.dto.RiderDto;
import com.uber.booking.entity.Rider;
import com.uber.booking.services.RiderService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/uber/riders")
public class RiderController {

	@Autowired
	private RiderService riderService;
	
	// create 
	@PostMapping("/createRider")
	public ResponseEntity<String> createRider(@Valid @RequestBody RiderDto riderDto) {
		
		String rider = riderService.createRider(riderDto);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(rider);
		
	}
	
	@GetMapping("/getRider/{id}")
	public ResponseEntity<Rider> fetchRiderById(@PathVariable Long id){
		
		Rider riderById = riderService.getRiderById(id);
		
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(riderById);
	}
	
	// update
	@PutMapping("/updateRider/{id}")
	public ResponseEntity<Rider> updateRiderById(@PathVariable Long id,@Valid @RequestBody RiderDto riderDto){
		
		Rider updatedRider = riderService.updateRiderById(id, riderDto);
		
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(updatedRider);
		
	}
	
	@DeleteMapping("/deleteRider/{id}")
	public ResponseEntity<String> deleteById(@PathVariable Long id) {
		
		String deleteRiderById = riderService.deleteRiderById(id);
		
	
		return	ResponseEntity.status(HttpStatus.ACCEPTED).body(deleteRiderById);
		
	}
	
}
