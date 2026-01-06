package com.example.covoituragebooking.service;

import com.example.covoituragebooking.model.Booking;

import java.util.List;

public interface BookingService {

    Booking createBooking(Booking booking);

    Booking confirmBooking(Long bookingId);

    Booking cancelBooking(Long bookingId);

    Booking getBookingById(Long id);

    List<Booking> getBookingsByPassenger(Long passengerId);

    List<Booking> getBookingsByDriver(Long driverId);

    List<Booking> getAllBookings();
}
