package com.spring.service.impl;

import java.util.List;


import javax.transaction.Transactional;

import org.springframework.stereotype.Service;

import com.spring.dao.PremiumFeatureDAO;
import com.spring.model.PremiumFeature;
import com.spring.service.PremiumFeatureService;

@Service
@Transactional

public class PremiumFeatureServiceImpl implements PremiumFeatureService {

    private PremiumFeatureDAO premiumFeatureDAO;

    public PremiumFeatureServiceImpl(PremiumFeatureDAO premiumFeatureDAO) {
        this.premiumFeatureDAO = premiumFeatureDAO;
    }

    @Override
    public void addPremiumFeature(PremiumFeature premiumFeature) {
        premiumFeatureDAO.save(premiumFeature);
    }

    @Override
    public List<PremiumFeature> getPremiumFeaturesByUser(String userEmail) {
        return premiumFeatureDAO.findByUserEmail(userEmail);
    }

    @Override
    public void updatePremiumFeature(PremiumFeature premiumFeature) {
        premiumFeatureDAO.update(premiumFeature);
    }
    
    @Override
    public List<PremiumFeature> getAllPremiumFeatures() {
        return premiumFeatureDAO.findAll();
    }

    
}
