package com.spring.ai.trip.controller;

import com.spring.ai.trip.dto.TripPlan;
import com.spring.ai.trip.dto.TripPlanResponse;
import com.spring.ai.trip.service.TripService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("ai/")
public class TripController {


    private final TripService tripService;

    public TripController(TripService tripService) {
        this.tripService = tripService;
    }
    @GetMapping("trip-plan")
    public TripPlan generateTripPlan(@RequestParam String prompt) {
        return tripService.generateTripPlan(prompt);
    }

    @GetMapping("trip-plan-string")
    public TripPlanResponse generateTripPlanString(@RequestParam String prompt) {
        return tripService.generateTripPlanResponse(prompt);
    }

}
