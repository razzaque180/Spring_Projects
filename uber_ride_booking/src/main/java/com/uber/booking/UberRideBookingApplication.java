package com.uber.booking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;





@OpenAPIDefinition(
	    info = @Info (
	        title = "Uber Booking Management API",
	        version = "1.0",
	        description = "API for managing Uber Booking System"
	    )
	)
@SpringBootApplication
public class UberRideBookingApplication {

	public static void main(String[] args) {
		SpringApplication.run(UberRideBookingApplication.class, args);
	}

}
