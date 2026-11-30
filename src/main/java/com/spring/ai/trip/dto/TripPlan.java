package com.spring.ai.trip.dto;

import java.util.List;

public record TripPlan(String destination, Integer numOfDays, List<Plan> plans) {
}
