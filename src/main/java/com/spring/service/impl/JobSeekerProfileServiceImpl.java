package com.spring.service.impl;

import com.spring.dao.JobSeekerProfileDAO;

import com.spring.model.JobSeekerProfile;
import com.spring.service.JobSeekerProfileService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import javax.transaction.Transactional;
@Transactional
@Service
public class JobSeekerProfileServiceImpl implements JobSeekerProfileService {

    @Autowired
    private JobSeekerProfileDAO profileDAO;

    @Override
    public JobSeekerProfile createProfile(JobSeekerProfile profile) {
        // check if profile already exists for email
        JobSeekerProfile existing = profileDAO.findByEmail(profile.getEmail());
        if (existing != null) {
            throw new RuntimeException("Profile already exists for this email");
        }
        return profileDAO.save(profile);
    }

    @Override
    public JobSeekerProfile updateProfile(Long id, JobSeekerProfile profile) {
        JobSeekerProfile existing = profileDAO.findById(id);
        if (existing == null) {
            throw new RuntimeException("Profile not found");
        }

        // update fields
        existing.setFullName(profile.getFullName());
        existing.setPhone(profile.getPhone());
        existing.setAddress(profile.getAddress());
        existing.setBio(profile.getBio());
        existing.setPhotoUrl(profile.getPhotoUrl());
        // Add more fields if needed

        return profileDAO.update(existing);
    }

    @Override
    public void deleteProfile(Long id) {
        profileDAO.delete(id);
    }

    @Override
    public JobSeekerProfile getProfileById(Long id) {
        return profileDAO.findById(id);
    }

    @Override
    public JobSeekerProfile getProfileByEmail(String email) {
        return profileDAO.findByEmail(email);
    }

    @Override
    public List<JobSeekerProfile> getAllProfiles() {
        return profileDAO.findAll();
    }
}
