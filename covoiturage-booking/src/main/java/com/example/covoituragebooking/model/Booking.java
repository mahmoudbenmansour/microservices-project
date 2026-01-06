package com.example.covoituragebooking.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long passengerId;

    @Column(nullable = false)
    private Long driverId;

    @Column(nullable = false)
    private Long tripId;

    @Column(nullable = false)
    private int seatsBooked;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status;

    @Column(nullable = false)
    private Double price;

    @Column(nullable = false)
    private LocalDateTime bookingDate;

    public Booking() {
    }

    public Booking(Long id, Long passengerId, Long driverId, Long tripId, int seatsBooked, BookingStatus status, Double price, LocalDateTime bookingDate) {
        this.id = id;
        this.passengerId = passengerId;
        this.driverId = driverId;
        this.tripId = tripId;
        this.seatsBooked = seatsBooked;
        this.status = status;
        this.price = price;
        this.bookingDate = bookingDate;
    }

    public Long getPassengerId() {
        return passengerId;
    }

    public Long getId() {
        return id;
    }

    public Long getDriverId() {
        return driverId;
    }

    public Long getTripId() {
        return tripId;
    }

    public int getSeatsBooked() {
        return seatsBooked;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public Double getPrice() {
        return price;
    }

    public LocalDateTime getBookingDate() {
        return bookingDate;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setPassengerId(Long passengerId) {
        this.passengerId = passengerId;
    }

    public void setDriverId(Long driverId) {
        this.driverId = driverId;
    }

    public void setTripId(Long tripId) {
        this.tripId = tripId;
    }

    public void setSeatsBooked(int seatsBooked) {
        this.seatsBooked = seatsBooked;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public void setBookingDate(LocalDateTime bookingDate) {
        this.bookingDate = bookingDate;
    }
}
