package com.spring.dao;

import java.util.List;

import com.spring.model.PremiumFeature;

public interface PremiumFeatureDAO {
    void save(PremiumFeature premiumFeature);
    List<PremiumFeature> findByUserEmail(String email);
    void update(PremiumFeature premiumFeature);
    PremiumFeature findById(Long id);
    List<PremiumFeature> findAll();

}