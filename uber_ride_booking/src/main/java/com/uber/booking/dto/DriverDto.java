package com.uber.booking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DriverDto {

    @NotBlank(message = "Name cannot be empty!")
    @Size(min = 3, max = 40, message = "Name must be between 3 to 40 chars!")
    private String name;

    @NotBlank(message = "Number cannot be empty!")
    @Pattern(regexp = "\\d{10}", message = "Phone number must be exactly 10 digits")
    private String phone;

    @NotBlank(message = "Vehicle number cannot be empty!")
    @Pattern(regexp = "\\d{12}", message = "Vehicle number must be exactly 12 digits")
    private String vehicleNumber;

    @NotBlank(message = "Vehicle number cannot be empty!") // we can add not null with Boolean
    @Size(min = 3, max=10, message = "availability must be between 3 to 10 chars! like Yes or No")
    private String availability;

    @NotBlank(message = "CurrentLocation cannot be empty!")
    private String currentLocation;
}

