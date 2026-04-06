package com.busbooking.backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.busbooking.backend.model.Bus;
import com.busbooking.backend.repository.BusRepository;

@Service
public class BusService {

    @Autowired
    private BusRepository repo;

    public List<Bus> search(String from, String to) {
        return repo.findByFromCityAndToCity(from, to);
    }
}