package com.busbooking.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.busbooking.backend.model.Bus;
import com.busbooking.backend.service.BusService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/bus")
public class BusController {

    @Autowired
    private BusService service;

    @GetMapping("/search")
    public List<Bus> search(@RequestParam String from,
                            @RequestParam String to) {
        return service.search(from, to);
    }
}