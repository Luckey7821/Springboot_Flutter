package com.spring.service;

import com.spring.model.JobApplication;
import java.util.List;
import java.util.Map;

public interface JobApplicationService {
    JobApplication apply(JobApplication application);
    boolean hasAlreadyApplied(Integer jobId, String email);
    List<JobApplication> getByApplicantEmail(String email);
    List<JobApplication> getByJobId(Integer jobId);
    JobApplication getById(Integer id);
    JobApplication changeStatus(Integer id, String status);
    Map<String, Integer> getStatusCountByEmail(String email);//new for status count
    Map<String, Integer> getApplicationCountsByEmail(String email);// for total application

    Map<String, Integer> getStatusCountByJobId(Integer jobId);//for recruiter dashboard
 // For job-wise application counts
    Map<String, Integer> getApplicationCountsByJobId(Integer jobId);


}
