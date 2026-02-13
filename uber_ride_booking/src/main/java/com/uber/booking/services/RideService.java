package com.uber.booking.services;

import java.util.List;

import com.uber.booking.dto.RideDto;
import com.uber.booking.entity.Ride;

public interface RideService {

	String bookRide(RideDto rideDto);

	Ride getRideById(Long id);

	List<Ride> getRidesByRider(Long riderId);

	Ride cancelRide(Long id);
	
}
