
package com.TripWarRoom.backend.service;

import com.TripWarRoom.backend.dto.TripResponse;
import com.TripWarRoom.backend.entity.Trip;
import com.TripWarRoom.backend.repository.TripRepository;

import org.springframework.stereotype.Service;
import com.TripWarRoom.backend.dto.TripRequest;

import java.util.List;

@Service
public class TripService {

    private final TripRepository tripRepository;

    public TripService(TripRepository tripRepository) {
        this.tripRepository = tripRepository;
    }

    // Create a new trip
    public TripResponse createTrip(TripRequest request) {

        validateTrip(request);

        Trip trip = new Trip();
        updateTripDetails(trip, request);

        Trip savedTrip = tripRepository.save(trip);

        return convertToResponse(savedTrip);
    }

    // Get all trips
    public List<TripResponse> getAllTrips() {

        return tripRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Get trip using ID
    public TripResponse getTripById(Long id) {

        Trip trip = findTrip(id);

        return convertToResponse(trip);
    }

    // Update an existing trip
    public TripResponse updateTrip(Long id, TripRequest request) {

        validateTrip(request);

        Trip trip = findTrip(id);
        updateTripDetails(trip, request);

        Trip updatedTrip = tripRepository.save(trip);

        return convertToResponse(updatedTrip);
    }

    // Delete a trip
    public String deleteTrip(Long id) {

        Trip trip = findTrip(id);

        tripRepository.delete(trip);

        return "Trip deleted successfully";
    }

    private Trip findTrip(Long id) {

        return tripRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Trip not found with ID: " + id));
    }

    private void updateTripDetails(Trip trip, TripRequest request) {

        trip.setTitle(request.getTitle());
        trip.setDestination(request.getDestination());
        trip.setStartDate(request.getStartDate());
        trip.setEndDate(request.getEndDate());
        trip.setBudget(request.getBudget());
        trip.setDescription(request.getDescription());
    }

    private TripResponse convertToResponse(Trip trip) {

        return new TripResponse(
                trip.getId(),
                trip.getTitle(),
                trip.getDestination(),
                trip.getStartDate(),
                trip.getEndDate(),
                trip.getBudget(),
                trip.getDescription()
        );
    }

    private void validateTrip(TripRequest request) {

        if (request.getTitle() == null || request.getTitle().isBlank()) {
            throw new IllegalArgumentException("Trip title is required");
        }

        if (request.getDestination() == null ||
                request.getDestination().isBlank()) {
            throw new IllegalArgumentException("Destination is required");
        }

        if (request.getStartDate() == null ||
                request.getEndDate() == null) {
            throw new IllegalArgumentException("Travel dates are required");
        }

        if (request.getEndDate().isBefore(request.getStartDate())) {
            throw new IllegalArgumentException(
                    "End date cannot be before start date");
        }

        if (request.getBudget() == null || request.getBudget() <= 0) {
            throw new IllegalArgumentException(
                    "Budget must be greater than zero");
        }
    }
}
