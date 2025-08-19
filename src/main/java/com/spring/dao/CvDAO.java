package com.spring.dao;


import java.util.List;

import com.spring.model.CV;

public interface CvDAO {
    CV save(CV cv);
    CV update(CV cv);
    void delete(Long id);
    CV findById(Long id);
    List<CV> findByUserEmail(String email);
    List<CV> findRecent(int days);
    List<CV> findAll();
}
