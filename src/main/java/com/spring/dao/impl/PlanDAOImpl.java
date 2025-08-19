package com.spring.dao.impl;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dao.PlanDAO;
import com.spring.model.Plan;

@Repository
@Transactional
public class PlanDAOImpl implements PlanDAO {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Plan save(Plan plan) {
        entityManager.persist(plan);
        return plan;
    }

    @Override
    public Plan update(Plan plan) {
        return entityManager.merge(plan);
    }

    @Override
    public void delete(Long id) {
        Plan plan = findById(id);
        if (plan != null) {
            entityManager.remove(plan);
        }
    }

    @Override
    public Plan findById(Long id) {
        return entityManager.find(Plan.class, id);
    }

    @Override
    public List<Plan> findAll() {
        return entityManager.createQuery("SELECT p FROM Plan p", Plan.class).getResultList();
    }
}