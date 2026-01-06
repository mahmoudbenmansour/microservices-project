package org.example.tripservice.services;


import org.example.tripservice.entities.Trip;

import java.util.List;

public interface TripService {

    Trip createTrip(Trip trip);

    Trip updateTrip(Long id, Trip trip);

    void deleteTrip(Long id);

    Trip getTripById(Long id);

    List<Trip> getAllTrips();

    List<Trip> getTripsByDriver(Long driverId);
}
