package com.spring.service;

import java.util.List;

import com.spring.model.PremiumFeature;

public interface PremiumFeatureService {
    void addPremiumFeature(PremiumFeature premiumFeature);
    List<PremiumFeature> getPremiumFeaturesByUser(String userEmail);
    void updatePremiumFeature(PremiumFeature premiumFeature);
    public List<PremiumFeature> getAllPremiumFeatures();

}