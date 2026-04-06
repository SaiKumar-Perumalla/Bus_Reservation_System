package com.busbooking.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.busbooking.backend.model.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}