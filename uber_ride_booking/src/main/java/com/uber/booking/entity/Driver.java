package com.uber.booking.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Driver {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 40)
    private String name;
    @Column(length = 10,unique = true)
    private String phone;
    @Column(length = 12)
    private String vehicleNumber;
    @Column(length = 10)
    private String availability;
    private String currentLocation;
    
    
}

