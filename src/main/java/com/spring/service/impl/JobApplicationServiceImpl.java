package com.spring.service.impl;

import com.spring.dao.JobApplicationDAO;
import com.spring.model.JobApplication;
import com.spring.service.JobApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

@Service
@Transactional
public class JobApplicationServiceImpl implements JobApplicationService {

    @Autowired
    private JobApplicationDAO dao;
    
    @Override
    public JobApplication apply(JobApplication application) {
        if (hasAlreadyApplied(application.getJobId(), application.getApplicantEmail())) {
            throw new RuntimeException("Already applied for this job");
        }
        dao.save(application);
        return application;
    }

    


    @Override
    public boolean hasAlreadyApplied(Integer jobId, String email) {
        return dao.findByJobIdAndEmail(jobId, email) != null;
    }

    @Override
    public List<JobApplication> getByApplicantEmail(String email) {
        return dao.findByApplicantEmail(email);
    }

    @Override
    public List<JobApplication> getByJobId(Integer jobId) {
        return dao.findByJobId(jobId);
    }

    @Override
    public JobApplication getById(Integer id) {
        return dao.findById(id);
    }

    @Override
    public JobApplication changeStatus(Integer id, String status) {
        dao.updateStatus(id, status);
        return dao.findById(id);
    }
    
    @Override
    public Map<String, Integer> getStatusCountByEmail(String email) {  //new for application count
        return dao.getStatusCountByEmail(email);
    }
    
    //for total application
    @Override
    public Map<String, Integer> getApplicationCountsByEmail(String email) {
        return dao.getApplicationCountsByEmail(email);
    }
    //for recruiter dashboard
    @Override
    public Map<String, Integer> getStatusCountByJobId(Integer jobId) {
        return dao.getStatusCountByJobId(jobId);
    }

    @Override
    public Map<String, Integer> getApplicationCountsByJobId(Integer jobId) {
        return dao.getApplicationCountsByJobId(jobId);
    }


}
