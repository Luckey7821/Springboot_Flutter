package com.spring.dao;

import com.spring.model.JobSeekerProfile;
import java.util.List;

public interface JobSeekerProfileDAO {

    JobSeekerProfile save(JobSeekerProfile profile);

    JobSeekerProfile update(JobSeekerProfile profile);

    void delete(Long id);

    JobSeekerProfile findById(Long id);

    JobSeekerProfile findByEmail(String email);

    List<JobSeekerProfile> findAll();
}
