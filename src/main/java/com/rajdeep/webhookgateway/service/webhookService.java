package com.rajdeep.webhookgateway.service;

import org.springframework.stereotype.Service;

@Service
public class webhookService {
     public boolean processWebhook(
            String sourceSlug,
            String eventId,
            String payload) {

        if (eventId == null || eventId.isBlank()) {
            return false;
        }

        System.out.println("Source: " + sourceSlug);
        System.out.println("Event ID: " + eventId);

        return true;
    }
}
