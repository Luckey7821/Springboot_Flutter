package com.spring.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dao.JobAlertDAO;
import com.spring.model.JobAlert;
import com.spring.service.JobAlertService;

import java.util.List;

@Service
@Transactional
public class JobAlertServiceImpl implements JobAlertService {

    @Autowired
    private JobAlertDAO jobAlertDAO;

    @Override
    public void saveAlert(JobAlert alert) {
        jobAlertDAO.saveAlert(alert);
    }

    @Override
    public List<JobAlert> getAllAlerts() {
        return jobAlertDAO.getAllAlerts();
    }

    @Override
    public void toggleAlert(Long id, boolean status) {
        jobAlertDAO.toggleAlert(id, status);
    }

    @Override
    public void deleteAlert(Long id) {
        jobAlertDAO.deleteAlert(id);
    }
}