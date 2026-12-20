package com.TripWarRoom.backend.repository;

import com.TripWarRoom.backend.entity.Trip;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TripRepository
        extends JpaRepository<Trip, Long> {


}
