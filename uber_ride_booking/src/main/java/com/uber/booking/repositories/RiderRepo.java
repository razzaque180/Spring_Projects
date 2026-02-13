package com.uber.booking.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uber.booking.entity.Rider;

public interface RiderRepo extends JpaRepository<Rider, Long> {

    boolean existsByEmailIgnoreCase(String email);
}

