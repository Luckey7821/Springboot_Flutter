package com.spring.service.impl;

import com.spring.dao.CvDAO;
import com.spring.model.CV;
import com.spring.service.CvService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CvServiceImpl implements CvService {

    @Autowired
    private CvDAO cvDAO;

    @Override
    public CV createCv(CV cv) {
        return cvDAO.save(cv);
    }

    @Override
    public CV updateCv(Long id, CV updatedCv) {
        CV existing = cvDAO.findById(id);
        if (existing == null) return null;

        existing.setFullName(updatedCv.getFullName());
        existing.setProfession(updatedCv.getProfession());
        existing.setSummary(updatedCv.getSummary());
        existing.setContactPhone(updatedCv.getContactPhone());
        existing.setContactEmail(updatedCv.getContactEmail());
        existing.setAddress(updatedCv.getAddress());
        existing.setExperiences(updatedCv.getExperiences());
        existing.setEducations(updatedCv.getEducations());
        existing.setSkills(updatedCv.getSkills());
        existing.setProjects(updatedCv.getProjects());
        existing.setLanguages(updatedCv.getLanguages());

        return cvDAO.update(existing);
    }

    @Override
    public void deleteCv(Long id) {
        cvDAO.delete(id);
    }

    @Override
    public CV getCvById(Long id) {
        return cvDAO.findById(id);
    }

    @Override
    public List<CV> getCvsByUser(String email) {
        return cvDAO.findByUserEmail(email);
    }

    @Override
    public List<CV> getRecentCvs(int days) {
        return cvDAO.findRecent(days);
    }

    @Override
    public List<CV> getAllCvs() {
        return cvDAO.findAll();
    }

    @Override
    public CV rateCv(Long cvId, int rating, String recruiterEmail) {
        CV cv = cvDAO.findById(cvId);
        if (cv == null) return null;

        double totalScore = cv.getRatingAverage() * cv.getRatingCount();
        totalScore += rating;
        cv.setRatingCount(cv.getRatingCount() + 1);
        cv.setRatingAverage(totalScore / cv.getRatingCount());

        return cvDAO.update(cv);
    }
}
