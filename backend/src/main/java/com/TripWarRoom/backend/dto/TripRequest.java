package com.TripWarRoom.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record TripRequest(@NotBlank(message = "Trip name is required")
                          String name,

                          @NotBlank(message = "Destination is required")
                          String destination,

                          @NotNull(message = "Start date is required")
                          LocalDate startDate,

                          @NotNull(message = "End date is required")
                          LocalDate endDate) {
}
