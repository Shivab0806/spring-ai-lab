package com.spring.ai.trip.dto;

import java.util.List;

public record TripPlanResponse(

        TripSummary tripSummary,
        BudgetOverview budgetOverview,
        TransportationPlan transportationPlan,
        List<ItineraryDay> itinerary,
        List<HotelRecommendation> hotels,
        List<RestaurantRecommendation> restaurants,
        List<String> packingSuggestions,
        List<String> safetyTips

) {

    public record TripSummary(
            String destination,
            String startDate,
            String endDate,
            Integer totalDays,
            Integer travelers,
            String tripType
    ) {
    }

    public record BudgetOverview(
            Double transportCost,
            Double accommodationCost,
            Double foodCost,
            Double activityCost,
            Double miscellaneousCost,
            Double totalCost
    ) {
    }

    public record TransportationPlan(
            String arrivalMode,
            String localTransport,
            String departureMode,
            List<TransportSegment> segments
    ) {
    }

    public record TransportSegment(
            String from,
            String to,
            String mode,
            String duration,
            Double estimatedCost
    ) {
    }

    public record ItineraryDay(
            Integer dayNumber,
            String date,
            String theme,
            List<Activity> morningActivities,
            List<Activity> afternoonActivities,
            List<Activity> eveningActivities
    ) {
    }

    public record Activity(
            String title,
            String description,
            String location,
            String startTime,
            String endTime,
            Double estimatedCost,
            String travelTime
    ) {
    }

    public record HotelRecommendation(
            String category,
            String hotelName,
            String location,
            Double pricePerNight,
            Double rating,
            String description
    ) {
    }

    public record RestaurantRecommendation(
            String name,
            String cuisine,
            String location,
            Double rating,
            String priceRange
    ) {
    }
}


