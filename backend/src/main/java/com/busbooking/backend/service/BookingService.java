package com.busbooking.backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.busbooking.backend.exception.ResourceNotFoundException;
import com.busbooking.backend.model.Booking;
import com.busbooking.backend.repository.BookingRepository;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    public Booking createBooking(Booking booking) {
        return bookingRepository.save(booking);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id " + id));
}

    public Booking updateBooking(Long id, Booking updatedBooking) {
        Booking booking = bookingRepository.findById(id).orElse(null);

        if (booking != null) {
            booking.setPassengerName(updatedBooking.getPassengerName());
            booking.setSource(updatedBooking.getSource());
            booking.setDestination(updatedBooking.getDestination());
            return bookingRepository.save(booking);
        }

        return null;
    }

    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }
}