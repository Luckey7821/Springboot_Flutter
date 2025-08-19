package com.spring.dao.impl;

import java.util.ArrayList;


import java.util.List;
import java.util.stream.Collectors;

import com.spring.dao.PremiumFeatureDAO;
import com.spring.model.PremiumFeature;

import org.springframework.stereotype.Repository;

@Repository
public class PremiumFeatureDAOImpl implements PremiumFeatureDAO {

    private List<PremiumFeature> premiumFeatures = new ArrayList<>();

    @Override
    public void save(PremiumFeature premiumFeature) {
        // ID generation simulation
        premiumFeature.setId((long) (premiumFeatures.size() + 1));
        premiumFeatures.add(premiumFeature);
    }

    @Override
    public List<PremiumFeature> findByUserEmail(String email) {
        return premiumFeatures.stream()
                .filter(p -> p.getUserEmail().equals(email))
                .collect(Collectors.toList());
    }

    @Override
    public void update(PremiumFeature premiumFeature) {
        for (int i = 0; i < premiumFeatures.size(); i++) {
            if (premiumFeatures.get(i).getId().equals(premiumFeature.getId())) {
                premiumFeatures.set(i, premiumFeature);
                return;
            }
        }
    }

    @Override
    public PremiumFeature findById(Long id) {
        return premiumFeatures.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
    
    @Override
    public List<PremiumFeature> findAll() {
        return premiumFeatures;  // Assuming you keep list in-memory
    }

}