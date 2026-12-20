package com.TripWarRoom.backend.controller;

import com.TripWarRoom.backend.dto.TripRequest;
import com.TripWarRoom.backend.dto.TripResponse;
import com.TripWarRoom.backend.service.TripService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/api/trips")
public class TripController {

    private final TripService tripService;

    public TripController(TripService tripService) {
        this.tripService = tripService;
    }

    // Create Trip
    @PostMapping
    public Mono<ResponseEntity<TripResponse>> createTrip(
            @Valid @RequestBody TripRequest request) {

        return tripService.createTrip(request)
                .map(response ->
                        ResponseEntity
                                .status(HttpStatus.CREATED)
                                .body(response)
                );
    }

    // Get All Trips
    @GetMapping
    public Mono<List<TripResponse>> getAllTrips() {

        return tripService.getAllTrips();
    }

    // Get Trip By ID
    @GetMapping("/{id}")
    public Mono<TripResponse> getTripById(
            @PathVariable Long id) {

        return tripService.getTripById(id);
    }
}