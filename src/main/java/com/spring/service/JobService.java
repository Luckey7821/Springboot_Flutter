package com.spring.service;

import com.spring.model.Job;

import java.util.List;

public interface JobService {
    Job createJob(Job job);
    List<Job> getAllJobs();
    List<Job> getApprovedJobs();
    List<Job> getJobsByRecruiter(String email);
    Job approveJob(Long jobId);
    void deleteJob(Long jobId);
    void autoDeleteExpiredJobs();
    //new 3 for job count
    long getTotalJobsCount();

    long getTotalJobsCountByRecruiter(String email);

    List<Job> getRecentJobs();

}
