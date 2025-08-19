package com.spring.service;

import com.spring.model.JobSeekerProfile;
import java.util.List;

public interface JobSeekerProfileService {

    JobSeekerProfile createProfile(JobSeekerProfile profile);

    JobSeekerProfile updateProfile(Long id, JobSeekerProfile profile);

    void deleteProfile(Long id);

    JobSeekerProfile getProfileById(Long id);

    JobSeekerProfile getProfileByEmail(String email);

    List<JobSeekerProfile> getAllProfiles();
}
