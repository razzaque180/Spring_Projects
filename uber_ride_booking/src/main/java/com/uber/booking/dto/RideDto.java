package com.uber.booking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RideDto {

	@NotNull(message = "Rider Id is mandatory")
	private Long riderId;

	@NotBlank(message = "driver ID cannot be empty")
	private Long driverId;

	@NotBlank(message = "Source cannot be empty")
	private String source;

	@NotBlank(message = "Destination cannot be empty")
	private String destination;
}
