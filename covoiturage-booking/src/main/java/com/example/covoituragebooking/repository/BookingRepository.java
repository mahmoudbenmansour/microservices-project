package com.example.covoituragebooking.repository;


import com.example.covoituragebooking.model.Booking;
import com.example.covoituragebooking.model.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByPassengerId(Long passengerId);

    List<Booking> findByDriverId(Long driverId);

    List<Booking> findByTripId(Long tripId);

    List<Booking> findByStatus(BookingStatus status);
}
