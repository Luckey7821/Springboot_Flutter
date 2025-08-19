package com.spring.dao;

import com.spring.model.JobApplication;
import java.util.List;
import java.util.Map;

public interface JobApplicationDAO {
    void save(JobApplication application);
    JobApplication findByJobIdAndEmail(Integer jobId, String email);
    List<JobApplication> findByApplicantEmail(String email);
    List<JobApplication> findByJobId(Integer jobId);
    JobApplication findById(Integer id);
    void updateStatus(Integer id, String status);
    Map<String, Integer> getStatusCountByEmail(String email); //new for status count
    Map<String, Integer> getApplicationCountsByEmail(String email);//new for total application
    Map<String, Integer> getStatusCountByJobId(Integer jobId);//for recruirer dashboard

    Map<String, Integer> getApplicationCountsByJobId(Integer jobId);
}
