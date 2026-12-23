
package com.TripWarRoom.backend.controller;

import com.TripWarRoom.backend.dto.TripRequest;
import com.TripWarRoom.backend.dto.TripResponse;
import com.TripWarRoom.backend.service.TripService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trips")
@CrossOrigin(origins = "*")
public class TripController {

    private final TripService tripService;

    public TripController(TripService tripService) {
        this.tripService = tripService;
    }

    // Create trip
    @PostMapping
    public TripResponse createTrip(@RequestBody TripRequest request) {
        return tripService.createTrip(request);
    }

    // Get all trips
    @GetMapping
    public List<TripResponse> getAllTrips() {
        return tripService.getAllTrips();
    }

    // Get trip by ID
    @GetMapping("/{id}")
    public TripResponse getTripById(@PathVariable Long id) {
        return tripService.getTripById(id);
    }

    // Update trip
    @PutMapping("/{id}")
    public TripResponse updateTrip(
            @PathVariable Long id,
            @RequestBody TripRequest request) {

        return tripService.updateTrip(id, request);
    }

    // Delete trip
    @DeleteMapping("/{id}")
    public String deleteTrip(@PathVariable Long id) {
        return tripService.deleteTrip(id);
    }
}
