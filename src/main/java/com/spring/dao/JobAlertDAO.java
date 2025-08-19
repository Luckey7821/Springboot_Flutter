package com.spring.dao;

import java.util.List;

import com.spring.model.JobAlert;

public interface JobAlertDAO {
    void saveAlert(JobAlert alert);
    List<JobAlert> getAllAlerts();
    void toggleAlert(Long id, boolean status);
    void deleteAlert(Long id);
}