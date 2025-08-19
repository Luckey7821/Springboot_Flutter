package com.spring.service;

import java.util.List;

import com.spring.model.Plan;

public interface PlanService {
    Plan savePlan(Plan plan);
    Plan updatePlan(Long id, Plan plan);
    void deletePlan(Long id);
    Plan getPlanById(Long id);
    List<Plan> getAllPlans();
}