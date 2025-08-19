package com.spring.service.impl;

import com.spring.dao.JobDAO;
import com.spring.model.Job;
import com.spring.service.JobService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class JobServiceImpl implements JobService {

    @Autowired
    private JobDAO jobDAO;

    @Override
    public Job createJob(Job job) {
        return jobDAO.save(job);
    }

    @Override
    public List<Job> getAllJobs() {
        return jobDAO.findAll();
    }

    @Override
    public List<Job> getApprovedJobs() {
        return jobDAO.findByApproved(true);
    }

    @Override
    public List<Job> getJobsByRecruiter(String email) {
        return jobDAO.findByCompanyEmail(email);
    }

    @Override
    public Job approveJob(Long jobId) {
        Job job = jobDAO.findById(jobId);
        if (job == null) throw new RuntimeException("Job not found");
        job.setApproved(true);
        return jobDAO.save(job);
    }

    @Override
    public void deleteJob(Long jobId) {
        jobDAO.deleteById(jobId);
    }

    @Override
    public void autoDeleteExpiredJobs() {
        List<Job> expiredJobs = jobDAO.findByDeadlineBefore(LocalDate.now());
        for (Job job : expiredJobs) {
            jobDAO.deleteById(job.getId());
        }
    }
    
    //new 3 for job count
    @Override
    public long getTotalJobsCount() {
        return jobDAO.countJobs();
    }

    @Override
    public long getTotalJobsCountByRecruiter(String email) {
        return jobDAO.countJobsByRecruiter(email);
    }

    @Override
    public List<Job> getRecentJobs() {
        return jobDAO.findRecentJobs();
    }

}
