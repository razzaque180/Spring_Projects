package com.uber.booking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.uber.booking.dto.RideDto;
import com.uber.booking.entity.Ride;
import com.uber.booking.services.RideService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/uber/rides")
public class RideController {

	@Autowired
	private RideService rideService;

	@PostMapping("/bookRide")
	public ResponseEntity<String> bookRide(@Valid @RequestBody RideDto rideDto) {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(rideService.bookRide(rideDto));
	}

	@GetMapping("/getRide/{id}")
	public ResponseEntity<Ride> getRide(@PathVariable Long id) {
	    return ResponseEntity.ok(rideService.getRideById(id));
	}


	@GetMapping("/rider/{riderId}")
	public ResponseEntity<List<Ride>> getRidesByRider(@PathVariable Long riderId) {
	    return ResponseEntity.ok(rideService.getRidesByRider(riderId));
	}


	@PutMapping("/cancelRide/{id}")
	public ResponseEntity<Ride> cancelRide(@PathVariable Long id) {
		return ResponseEntity.ok(rideService.cancelRide(id));
	}
}
