package com.TripWarRoom.backend.service;

import com.TripWarRoom.backend.dto.TripRequest;
import com.TripWarRoom.backend.dto.TripResponse;
import com.TripWarRoom.backend.entity.Trip;
import com.TripWarRoom.backend.repository.TripRepository;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.List;

@Service
public class TripService {

    private final TripRepository tripRepository;

    public TripService(TripRepository tripRepository) {
        this.tripRepository = tripRepository;
    }

    // Create Trip
    public Mono<TripResponse> createTrip(TripRequest request) {

        return Mono.fromCallable(() -> {

            if (request.endDate().isBefore(request.startDate())) {
                throw new IllegalArgumentException(
                        "End date cannot be before start date"
                );
            }

            Trip trip = new Trip(
                    request.name(),
                    request.destination(),
                    request.startDate(),
                    request.endDate()
            );

            Trip savedTrip = tripRepository.save(trip);

            return convertToResponse(savedTrip);

        }).subscribeOn(Schedulers.boundedElastic());
    }

    // Get All Trips
    public Mono<List<TripResponse>> getAllTrips() {

        return Mono.fromCallable(() ->

                tripRepository.findAll()
                        .stream()
                        .map(this::convertToResponse)
                        .toList()

        ).subscribeOn(Schedulers.boundedElastic());
    }

    // Get Trip By ID
    public Mono<TripResponse> getTripById(Long id) {

        return Mono.fromCallable(() -> {

            Trip trip = tripRepository.findById(id)
                    .orElseThrow(() ->
                            new ResponseStatusException(
                                    HttpStatus.NOT_FOUND,
                                    "Trip not found"
                            )
                    );

            return convertToResponse(trip);

        }).subscribeOn(Schedulers.boundedElastic());
    }

    // Convert Entity to DTO
    private TripResponse convertToResponse(Trip trip) {

        return new TripResponse(
                trip.getId(),
                trip.getName(),
                trip.getDestination(),
                trip.getStartDate(),
                trip.getEndDate()
        );
    }
}