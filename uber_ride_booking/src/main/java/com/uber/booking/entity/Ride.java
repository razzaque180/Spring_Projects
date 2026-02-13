package com.uber.booking.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.uber.booking.enums.RideStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Ride {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	// MANY RIDES -> ONE RIDER
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "rider_id", nullable = false)
	@JsonIgnoreProperties({"hibernateLazyInitializer","handler"})// Jackson converts Java objects into JSON (and JSON into Java objects
	private Rider rider;

	// MANY RIDES -> ONE DRIVER
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "driver_id")
	@JsonIgnoreProperties({"hibernateLazyInitializer","handler"})//Jackson converts Java objects into JSON (and JSON into Java objects
	private Driver driver;

	private String source;
	private String destination;
	private double fare;

	@Enumerated(EnumType.STRING)
	private RideStatus status;
}
