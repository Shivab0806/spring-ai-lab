package com.spring.ai.trip.service;

import com.spring.ai.trip.dto.TripPlan;
import com.spring.ai.trip.dto.TripPlanResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
public class TripService {

    @Value("classpath:prompts/trip_system_prompt.st")
    private Resource tripPlanSystemPrompt;

    private final ChatClient ollamaChatClient;

    public TripService(ChatClient ollamaChatClient) {
        this.ollamaChatClient = ollamaChatClient;
    }

    public TripPlan generateTripPlan(String prompt) {
     return ollamaChatClient.prompt(prompt).call().entity(TripPlan.class);
    }

    public TripPlanResponse generateTripPlanResponse(String prompt) {
        return ollamaChatClient.
                prompt().
                system(tripPlanSystemPrompt).
                user(prompt).
                call().
                entity(TripPlanResponse.class);
    }

}
