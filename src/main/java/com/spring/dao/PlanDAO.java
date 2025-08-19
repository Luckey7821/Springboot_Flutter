package com.spring.dao;

import java.util.List;

import com.spring.model.Plan;

public interface PlanDAO {
    Plan save(Plan plan);
    Plan update(Plan plan);
    void delete(Long id);
    Plan findById(Long id);
    List<Plan> findAll();
}