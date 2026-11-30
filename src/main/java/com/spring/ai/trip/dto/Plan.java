package com.spring.ai.trip.dto;

public record Plan(
        String fromLocation, String toLocation, String travelDate,
        String returnDate, String travelMode,
        String budget,String accommodationType, String activities, String specialRequests) {
}
