package com.uber.booking.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.uber.booking.entity.Driver;

@Repository
public interface DriverRepo extends JpaRepository<Driver, Long> {

	boolean existsByPhoneIgnoreCase(String phone);
	
}
