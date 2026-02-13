package com.uber.booking.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RiderDto {
	
		@Size(min = 3,max = 40,message = "Name must be between 3 to 40 chars!")
		@NotBlank(message = "Name cannot be empty")
	 	private String name;
		@Pattern(regexp = "\\d{10}", message = "Phone number must be exactly 10 digits")
		@NotBlank(message = "Phone cannot be empty")
		private String phone;
		@Email
		@NotBlank(message = "Email cannot be empty")
	    private String email;
		@Size(min = 3,max = 200,message = "Location must be between 3 to 200 chars!")
		@NotBlank(message = "current Location cannot be empty")
	    private String currentLocation;
	    
}
