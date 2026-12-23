
package com.TripWarRoom.backend.dto;

import java.time.LocalDate;

public class TripResponse {

    private Long id;
    private String title;
    private String destination;
    private LocalDate startDate;
    private LocalDate endDate;
    private Double budget;
    private String description;

    public TripResponse(Long id, String title, String destination,
                        LocalDate startDate, LocalDate endDate,
                        Double budget, String description) {

        this.id = id;
        this.title = title;
        this.destination = destination;
        this.startDate = startDate;
        this.endDate = endDate;
        this.budget = budget;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDestination() {
        return destination;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public Double getBudget() {
        return budget;
    }

    public String getDescription() {
        return description;
    }
}
