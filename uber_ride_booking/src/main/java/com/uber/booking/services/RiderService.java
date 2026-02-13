package com.uber.booking.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uber.booking.dto.RiderDto;
import com.uber.booking.entity.Rider;
import com.uber.booking.exception.ResourceNotFoundExceptionHandler;
import com.uber.booking.exception.ResourceAlreadyExistHandler;
import com.uber.booking.repositories.RiderRepo;

@Service
public class RiderService {


	@Autowired
	 private RiderRepo riderRepo;
	
	public String createRider(RiderDto riderDto) {
		
		if(riderRepo.existsByEmailIgnoreCase(riderDto.getEmail()))
		{
			throw new ResourceAlreadyExistHandler("Rider is Already Exist!");
		}
		
		Rider rider = new Rider();
		rider.setName(riderDto.getName());
		rider.setPhone(riderDto.getPhone());
		rider.setEmail(riderDto.getEmail());
		rider.setCurrentLocation(riderDto.getCurrentLocation());
		Rider saveRider = riderRepo.save(rider);
		return "Your Rider is Created and Id: " + saveRider.getId();		
		
	}
	
	public Rider getRiderById(Long id) {

	    return riderRepo.findById(id)
	            .orElseThrow(() ->
	                new ResourceNotFoundExceptionHandler("Rider not found with id: " + id)
	            );
	}

	
	// update rider

	public Rider updateRiderById(Long id, RiderDto riderDto) {
		
		Optional<Rider> byId = riderRepo.findById(id);
		if(byId.isPresent()) {
			Rider rider = byId.get();
			rider.setName(riderDto.getName());
			rider.setPhone(riderDto.getPhone());
			rider.setEmail(riderDto.getEmail());
			rider.setCurrentLocation(riderDto.getCurrentLocation());
			return riderRepo.save(rider);
		}	
		
		else {
			throw new ResourceNotFoundExceptionHandler("Rider not found with id: " + id);
		}
	}

	
	public String deleteRiderById(Long id) {
		
		Optional<Rider> byId = riderRepo.findById(id);
		
		if(byId.isPresent()) {
			riderRepo.deleteById(id);
			
			return "Record Deleted with ID: " + id;
		}	
			throw new ResourceNotFoundExceptionHandler("Rider not found with id: " + id);
		
	}
	
	
}
