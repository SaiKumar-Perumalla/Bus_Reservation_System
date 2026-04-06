package com.busbooking.backend.controller;
import com.busbooking.backend.service.SeatBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class SeatBookingController {

    @Autowired
    private SeatBookingService service;

    // GET seats
    @GetMapping("/seats/{busId}")
    public List<Integer> getSeats(@PathVariable Long busId) {
        return service.getBookedSeats(busId);
    }

    // BOOK seats
    @PostMapping("/book/{busId}")
    public void book(@PathVariable Long busId,
                     @RequestBody List<Integer> seats) {
        service.bookSeats(busId, seats);
    }
}