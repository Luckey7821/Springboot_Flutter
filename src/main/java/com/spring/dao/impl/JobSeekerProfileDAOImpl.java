package com.spring.dao.impl;

import com.spring.dao.JobSeekerProfileDAO;
import com.spring.model.JobSeekerProfile;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;

@Repository
@Transactional
public class JobSeekerProfileDAOImpl implements JobSeekerProfileDAO {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public JobSeekerProfile save(JobSeekerProfile profile) {
        entityManager.persist(profile);
        return profile;
    }

    @Override
    public JobSeekerProfile update(JobSeekerProfile profile) {
        return entityManager.merge(profile);
    }

    @Override
    public void delete(Long id) {
        JobSeekerProfile profile = findById(id);
        if (profile != null) {
            entityManager.remove(profile);
        }
    }

    @Override
    public JobSeekerProfile findById(Long id) {
        return entityManager.find(JobSeekerProfile.class, id);
    }

    @Override
    public JobSeekerProfile findByEmail(String email) {
        try {
            return entityManager.createQuery(
                    "SELECT p FROM JobSeekerProfile p WHERE p.email = :email", JobSeekerProfile.class)
                    .setParameter("email", email)
                    .getSingleResult();
        } catch (Exception e) {
            return null; // email not found
        }
    }

    @Override
    public List<JobSeekerProfile> findAll() {
        return entityManager.createQuery("SELECT p FROM JobSeekerProfile p", JobSeekerProfile.class)
                .getResultList();
    }
}
