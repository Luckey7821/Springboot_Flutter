package com.spring.dao;

import com.spring.model.CompanyProfile;
import java.util.List;

public interface CompanyProfileDAO {
    CompanyProfile save(CompanyProfile profile);
    CompanyProfile update(CompanyProfile profile);
    void delete(Long id);
    CompanyProfile findById(Long id);
    CompanyProfile findByEmail(String email);
    List<CompanyProfile> findAll();
}
