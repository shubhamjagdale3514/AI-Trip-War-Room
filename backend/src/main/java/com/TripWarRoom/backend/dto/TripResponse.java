package com.TripWarRoom.backend.dto;

import java.time.LocalDate;

public record TripResponse(Long id,
                           String name,
                           String destination,
                           LocalDate startDate,
                           LocalDate endDate) {
}
