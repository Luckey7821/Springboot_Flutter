package com.spring.dao.impl;

import com.spring.dao.JobDAO;
import com.spring.model.Job;


import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;

@Repository
@Transactional
public class JobDAOImpl implements JobDAO {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Job save(Job job) {
        if (job.getId() == null) {
            entityManager.persist(job);
            return job;
        } else {
            return entityManager.merge(job);
        }
    }

    @Override
    public List<Job> findAll() {
        return entityManager.createQuery("FROM Job", Job.class).getResultList();
    }

    @Override
    public List<Job> findByApproved(boolean approved) {
        return entityManager.createQuery("FROM Job j WHERE j.approved = :approved", Job.class)
                .setParameter("approved", approved)
                .getResultList();
    }

    @Override
    public List<Job> findByCompanyEmail(String email) {
        return entityManager.createQuery("FROM Job j WHERE j.companyEmail = :email", Job.class)
                .setParameter("email", email)
                .getResultList();
    }

    @Override
    public Job findById(Long id) {
        return entityManager.find(Job.class, id);
    }

    @Override
    public void deleteById(Long id) {
        Job job = findById(id);
        if (job != null) {
            entityManager.remove(job);
        }
    }

    @Override
    public List<Job> findByDeadlineBefore(LocalDate currentDate) {
        return entityManager.createQuery("FROM Job j WHERE j.deadline < :currentDate", Job.class)
                .setParameter("currentDate", currentDate)
                .getResultList();
    }
    
    //new  3 for job count
    
    @Override
    public long countJobs() {
        return entityManager.createQuery("SELECT COUNT(j) FROM Job j", Long.class)
                .getSingleResult();
    }

    @Override
    public long countJobsByRecruiter(String email) {
        return entityManager.createQuery("SELECT COUNT(j) FROM Job j WHERE j.companyEmail = :email", Long.class)
                .setParameter("email", email)
                .getSingleResult();
    }

    @Override
    public List<Job> findRecentJobs() {
        return entityManager.createQuery("FROM Job j WHERE j.approved = true ORDER BY j.postedDate DESC", Job.class)
                .setMaxResults(5)
                .getResultList();
    }

}
