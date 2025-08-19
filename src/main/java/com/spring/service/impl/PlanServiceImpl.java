package com.spring.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dao.PlanDAO;
import com.spring.model.Plan;
import com.spring.service.PlanService;

import java.util.List;

@Service
@Transactional
public class PlanServiceImpl implements PlanService {

    private final PlanDAO planDAO;

    public PlanServiceImpl(PlanDAO planDAO) {
        this.planDAO = planDAO;
    }

    @Override
    public Plan savePlan(Plan plan) {
        return planDAO.save(plan);
    }

    @Override
    public Plan updatePlan(Long id, Plan updatedPlan) {
        Plan existingPlan = planDAO.findById(id);
        if (existingPlan == null) throw new RuntimeException("Plan not found");

        existingPlan.setName(updatedPlan.getName());
        existingPlan.setDescription(updatedPlan.getDescription());
        existingPlan.setPrice(updatedPlan.getPrice());
        existingPlan.setDurationDays(updatedPlan.getDurationDays());
        existingPlan.setFeatures(updatedPlan.getFeatures());

        return planDAO.update(existingPlan);
    }

    @Override
    public void deletePlan(Long id) {
        planDAO.delete(id);
    }

    @Override
    public Plan getPlanById(Long id) {
        return planDAO.findById(id);
    }

    @Override
    public List<Plan> getAllPlans() {
        return planDAO.findAll();
    }
}