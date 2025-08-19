package com.spring.service;

import com.spring.model.CV;
import java.util.List;

public interface CvService {
    CV createCv(CV cv);
    CV updateCv(Long id, CV updatedCv);
    void deleteCv(Long id);
    CV getCvById(Long id);
    List<CV> getCvsByUser(String email);
    List<CV> getRecentCvs(int days);
    List<CV> getAllCvs();
    CV rateCv(Long cvId, int rating, String recruiterEmail);
}
