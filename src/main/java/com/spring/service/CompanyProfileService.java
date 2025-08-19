package com.spring.service;

import com.spring.model.CompanyProfile;

import java.util.List;

public interface CompanyProfileService {
    CompanyProfile create(CompanyProfile profile);
    CompanyProfile update(Long id, CompanyProfile profile);
    void delete(Long id);
    CompanyProfile getById(Long id);
    CompanyProfile getByEmail(String email);
    List<CompanyProfile> getAll();
}
