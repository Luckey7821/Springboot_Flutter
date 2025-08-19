package com.spring.dao.impl;

import org.springframework.stereotype.Repository;

import com.spring.dao.JobAlertDAO;
import com.spring.model.JobAlert;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
public class JobAlertDAOImpl implements JobAlertDAO {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void saveAlert(JobAlert alert) {
        entityManager.persist(alert);
    }

    @Override
    public List<JobAlert> getAllAlerts() {
        return entityManager.createQuery("FROM JobAlert", JobAlert.class).getResultList();
    }

    @Override
    public void toggleAlert(Long id, boolean status) {
        JobAlert alert = entityManager.find(JobAlert.class, id);
        if (alert != null) {
            alert.setActive(status);
            entityManager.merge(alert);
        }
    }

    @Override
    public void deleteAlert(Long id) {
        JobAlert alert = entityManager.find(JobAlert.class, id);
        if (alert != null) {
            entityManager.remove(alert);
        }
    }
}
