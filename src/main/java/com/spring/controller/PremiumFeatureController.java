package com.spring.controller;


import java.time.LocalDateTime;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.spring.model.PremiumFeature;
import com.spring.service.PremiumFeatureService;

@RestController
@RequestMapping("/api/premium")
@CrossOrigin(origins = "http://localhost:4200")
public class PremiumFeatureController {

    private final PremiumFeatureService premiumFeatureService;

    public PremiumFeatureController(PremiumFeatureService premiumFeatureService) {
        this.premiumFeatureService = premiumFeatureService;
    }

    // Add new premium feature subscription
    @PostMapping("/subscribe")
    public String subscribePremiumFeature(@RequestBody PremiumFeatureRequest request) {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime endDate = now.plusMonths(1);  // example 1 month subscription

        PremiumFeature premiumFeature = new PremiumFeature(
            request.getUserEmail(),
            request.getFeatureName(),
            now,
            endDate,
            true
        );

        premiumFeatureService.addPremiumFeature(premiumFeature);

        return "Premium feature subscribed successfully!";
    }
    
    @GetMapping
    public List<PremiumFeature> getAllPremiumFeatures() {
        return premiumFeatureService.getAllPremiumFeatures();
    }

    
    // Get premium features of user
    @GetMapping("/{userEmail}")
    public List<PremiumFeature> getUserPremiumFeatures(@PathVariable String userEmail) {
        return premiumFeatureService.getPremiumFeaturesByUser(userEmail);
    }
}

// DTO class for request
class PremiumFeatureRequest {
    private String userEmail;
    private String featureName;

    // getters & setters
    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }

    public String getFeatureName() { return featureName; }
    public void setFeatureName(String featureName) { this.featureName = featureName; }
}