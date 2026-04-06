package com.busbooking.backend.service;

import com.busbooking.backend.model.SeatBooking;
import com.busbooking.backend.repository.SeatBookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SeatBookingService {

    @Autowired
    private SeatBookingRepository repository;

    public List<Integer> getBookedSeats(Long busId) {
        return repository.findByBusId(busId)
                .stream()
                .map(SeatBooking::getSeatNumber)
                .collect(Collectors.toList());
    }

    public void bookSeats(Long busId, List<Integer> seats) {
        for (Integer seat : seats) {
            SeatBooking booking = new SeatBooking();
            booking.setBusId(busId);
            booking.setSeatNumber(seat);
            repository.save(booking);
        }
    }
}