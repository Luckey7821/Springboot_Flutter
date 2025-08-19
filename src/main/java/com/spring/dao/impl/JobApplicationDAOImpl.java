package com.spring.dao.impl;

import com.spring.dao.JobApplicationDAO;
import com.spring.model.JobApplication;

import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;

@Repository
@Transactional
public class JobApplicationDAOImpl implements JobApplicationDAO {

    @PersistenceContext
    private EntityManager em;

    @Override
    public void save(JobApplication application) {
        em.persist(application);
    }

    @Override
    public JobApplication findByJobIdAndEmail(Integer jobId, String email) {
        List<JobApplication> list = em.createQuery(
            "FROM JobApplication WHERE jobId = :jobId AND applicantEmail = :email", JobApplication.class)
            .setParameter("jobId", jobId)
            .setParameter("email", email)
            .getResultList();
        return list.isEmpty() ? null : list.get(0);
    }

    @Override
    public List<JobApplication> findByApplicantEmail(String email) {
        return em.createQuery("FROM JobApplication WHERE applicantEmail = :email", JobApplication.class)
                 .setParameter("email", email)
                 .getResultList();
    }

    @Override
    public List<JobApplication> findByJobId(Integer jobId) {
        return em.createQuery("FROM JobApplication WHERE jobId = :jobId", JobApplication.class)
                 .setParameter("jobId", jobId)
                 .getResultList();
    }

    @Override
    public JobApplication findById(Integer id) {
        return em.find(JobApplication.class, id);
    }
    
    

    @Override
    public void updateStatus(Integer id, String status) {
        JobApplication app = findById(id);
        if (app != null) {
            app.setStatus(status);
            em.merge(app);
        }
    }
    
    //new for status count
    @Override
    public Map<String, Integer> getStatusCountByEmail(String email) {
        // Native Query or JPQL to group by status and count
        List<Object[]> results = em.createQuery(
            "SELECT ja.status, COUNT(ja) FROM JobApplication ja WHERE ja.applicantEmail = :email GROUP BY ja.status", Object[].class)
            .setParameter("email", email)
            .getResultList();

        Map<String, Integer> statusCountMap = new HashMap<>();
        for (Object[] row : results) {
            String status = (String) row[0];
            Long count = (Long) row[1];
            statusCountMap.put(status, count.intValue());
        }
        return statusCountMap;
    }

    
    
    //new for total application
    @Override
    public Map<String, Integer> getApplicationCountsByEmail(String email) {
        Map<String, Integer> result = new HashMap<>();

        // Total applications
        Long total = em.createQuery(
                "SELECT COUNT(ja) FROM JobApplication ja WHERE ja.applicantEmail = :email", Long.class)
                .setParameter("email", email)
                .getSingleResult();
        result.put("total", total.intValue());

        // Last 7 days
        Long last7Days = em.createQuery(
                "SELECT COUNT(ja) FROM JobApplication ja WHERE ja.applicantEmail = :email AND ja.appliedAt >= :sevenDaysAgo",
                Long.class)
                .setParameter("email", email)
                .setParameter("sevenDaysAgo", java.time.LocalDateTime.now().minusDays(7))
                .getSingleResult();
        result.put("last7Days", last7Days.intValue());

        // Last 1 month (30 days)
        Long last30Days = em.createQuery(
                "SELECT COUNT(ja) FROM JobApplication ja WHERE ja.applicantEmail = :email AND ja.appliedAt >= :thirtyDaysAgo",
                Long.class)
                .setParameter("email", email)
                .setParameter("thirtyDaysAgo", java.time.LocalDateTime.now().minusDays(30))
                .getSingleResult();
        result.put("last30Days", last30Days.intValue());

        return result;
    }
    @Override
    public Map<String, Integer> getStatusCountByJobId(Integer jobId) { //for recruiter dashboard
        List<Object[]> results = em.createQuery(
            "SELECT ja.status, COUNT(ja) FROM JobApplication ja WHERE ja.jobId = :jobId GROUP BY ja.status",
            Object[].class)
            .setParameter("jobId", jobId)
            .getResultList();

        Map<String, Integer> statusCountMap = new HashMap<>();
        for (Object[] row : results) {
            String status = (String) row[0];
            Long count = (Long) row[1];
            statusCountMap.put(status, count.intValue());
        }
        return statusCountMap;
    }
    
    @Override
    public Map<String, Integer> getApplicationCountsByJobId(Integer jobId) {
        Map<String, Integer> result = new HashMap<>();

        // Total applications
        Long total = em.createQuery(
                "SELECT COUNT(ja) FROM JobApplication ja WHERE ja.jobId = :jobId", Long.class)
                .setParameter("jobId", jobId)
                .getSingleResult();
        result.put("total", total.intValue());

        // Last 7 days
        Long last7Days = em.createQuery(
                "SELECT COUNT(ja) FROM JobApplication ja WHERE ja.jobId = :jobId AND ja.appliedAt >= :sevenDaysAgo", Long.class)
                .setParameter("jobId", jobId)
                .setParameter("sevenDaysAgo", java.time.LocalDateTime.now().minusDays(7))
                .getSingleResult();
        result.put("last7Days", last7Days.intValue());

        // Last 30 days
        Long last30Days = em.createQuery(
                "SELECT COUNT(ja) FROM JobApplication ja WHERE ja.jobId = :jobId AND ja.appliedAt >= :thirtyDaysAgo", Long.class)
                .setParameter("jobId", jobId)
                .setParameter("thirtyDaysAgo", java.time.LocalDateTime.now().minusDays(30))
                .getSingleResult();
        result.put("last30Days", last30Days.intValue());

        return result;
    }



}
