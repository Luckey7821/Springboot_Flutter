package com.spring.controller;

import org.springframework.web.bind.annotation.*;

import com.spring.model.Subscription;
import com.spring.service.SubscriptionService;

import java.util.List;

@RestController
@RequestMapping("/api/subscriptions")
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    public SubscriptionController(SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    // Subscribe to a plan
    @PostMapping("/subscribe")
    public Subscription subscribe(
            @RequestParam Long userId,
            @RequestParam Long planId) {
        return subscriptionService.subscribe(userId, planId);
    }

    // Get all subscriptions of a user
    @GetMapping("/user/{userId}")
    public List<Subscription> getUserSubscriptions(@PathVariable Long userId) {
        return subscriptionService.getUserSubscriptions(userId);
    }
}