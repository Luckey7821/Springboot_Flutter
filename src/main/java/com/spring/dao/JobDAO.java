package com.spring.dao;

import com.spring.model.Job;
import java.time.LocalDate;
import java.util.List;

public interface JobDAO {
    Job save(Job job);
    List<Job> findAll();
    List<Job> findByApproved(boolean approved);
    List<Job> findByCompanyEmail(String email);
    Job findById(Long id);
    void deleteById(Long id);
    List<Job> findByDeadlineBefore(LocalDate currentDate);
    //new 3 for job count
    long countJobs();

    long countJobsByRecruiter(String email);

    List<Job> findRecentJobs();

}
