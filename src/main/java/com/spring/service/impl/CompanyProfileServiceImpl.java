package com.spring.service.impl;

import com.spring.dao.CompanyProfileDAO;
import com.spring.model.CompanyProfile;
import com.spring.service.CompanyProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyProfileServiceImpl implements CompanyProfileService {

    @Autowired
    private CompanyProfileDAO companyProfileDAO;

    @Override
    public CompanyProfile create(CompanyProfile profile) {
        return companyProfileDAO.save(profile);
    }

    @Override
    public CompanyProfile update(Long id, CompanyProfile profile) {
        CompanyProfile existing = companyProfileDAO.findById(id);
        if (existing == null) return null;

        existing.setCompanyName(profile.getCompanyName());
        existing.setIndustry(profile.getIndustry());
        existing.setLocation(profile.getLocation());
        existing.setWebsite(profile.getWebsite());
        existing.setDescription(profile.getDescription());
        existing.setPhone(profile.getPhone());

        return companyProfileDAO.update(existing);
    }

    @Override
    public void delete(Long id) {
        companyProfileDAO.delete(id);
    }

    @Override
    public CompanyProfile getById(Long id) {
        return companyProfileDAO.findById(id);
    }

    @Override
    public CompanyProfile getByEmail(String email) {
        return companyProfileDAO.findByEmail(email);
    }

    @Override
    public List<CompanyProfile> getAll() {
        return companyProfileDAO.findAll();
    }
}
