package com.uber.booking.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uber.booking.entity.Ride;

public interface RideRepo extends JpaRepository<Ride, Long> {

	List<Ride> findByRider_Id(Long riderId);
}

