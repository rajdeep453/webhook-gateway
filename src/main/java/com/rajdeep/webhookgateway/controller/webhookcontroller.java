package com.rajdeep.webhookgateway.controller;

import com.rajdeep.webhookgateway.service.WebhookService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WebhookController {

    private final WebhookService webhookService;

    public WebhookController(WebhookService webhookService) {
        this.webhookService = webhookService;
    }

    @PostMapping("/in/{sourceSlug}")
    public ResponseEntity<String> receiveWebhook(

            @PathVariable("sourceSlug") String sourceSlug,

            @RequestHeader(value = "X-Event-Id",
                           required = false) String eventId,

            @RequestBody String payload) {

        boolean success = webhookService.processWebhook(
                sourceSlug,
                eventId,
                payload
        );

        if (!success) {
            return ResponseEntity.badRequest()
                    .body("Event ID is missing");
        }

        return ResponseEntity.ok(
                "Webhook received successfully"
        );
    }
}