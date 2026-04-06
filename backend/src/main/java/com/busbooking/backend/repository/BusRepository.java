package com.busbooking.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.busbooking.backend.model.Bus;

public interface BusRepository extends JpaRepository<Bus, Long> {

    List<Bus> findByFromCityAndToCity(String fromCity, String toCity);

}