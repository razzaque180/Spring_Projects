package com.uber.booking.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uber.booking.dto.RideDto;
import com.uber.booking.entity.Driver;
import com.uber.booking.entity.Ride;
import com.uber.booking.enums.RideStatus;
import com.uber.booking.entity.Rider;
import com.uber.booking.exception.ResourceNotFoundExceptionHandler;
import com.uber.booking.repositories.DriverRepo;
import com.uber.booking.repositories.RideRepo;
import com.uber.booking.repositories.RiderRepo;

@Service
public class RideServiceImpl implements RideService {

	@Autowired
	private RideRepo rideRepo;

	@Autowired
	private RiderRepo riderRepo;

	@Autowired
	private DriverRepo driverRepo;

	@Override
	public String bookRide(RideDto rideDto) {

		// for rider
		Rider rider = riderRepo.findById(rideDto.getRiderId())
				.orElseThrow(() -> new ResourceNotFoundExceptionHandler("Rider not found"));

		Ride ride = new Ride();
		ride.setRider(rider);		// here setting Rider  when found
		ride.setSource(rideDto.getSource());
		ride.setDestination(rideDto.getDestination());
		ride.setFare(150.0);
		ride.setStatus(RideStatus.REQUESTED);

		// for driver
		if(rideDto.getDriverId() != null) {
			Driver driver = driverRepo.findById(rideDto.getDriverId())
					.orElseThrow(() -> new ResourceNotFoundExceptionHandler("Driver not found"));
			ride.setDriver(driver); // here setting driver when found
		}

		Ride savedRide = rideRepo.save(ride);
		return "Ride booked successfully with ID: " + savedRide.getId();
	}

	@Override
	public Ride getRideById(Long id) {
	    return rideRepo.findById(id)
	        .orElseThrow(() ->
	            new ResourceNotFoundExceptionHandler("Ride not found"));
	}


	@Override
	public List<Ride> getRidesByRider(Long riderId) {
	    return rideRepo.findByRider_Id(riderId);
	}


	@Override
	public Ride cancelRide(Long id) {
		Ride ride = getRideById(id);
		ride.setStatus(RideStatus.CANCELLED);
		return rideRepo.save(ride);
	}
}
