package com.spring.service.impl;

import com.spring.dao.CompanyDAO;
import com.spring.model.Company;
import com.spring.service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.transaction.Transactional;

@Transactional
@Service
public class CompanyServiceImpl implements CompanyService {

    @Autowired
    private CompanyDAO companyDAO;

    @Override
    public void createCompany(Company company) { companyDAO.save(company); }

    @Override
    public Company updateCompany(Long id, Company updated, String ownerEmail) {
        Company company = companyDAO.getById(id);
        if(company != null && company.getOwnerEmail().equals(ownerEmail)) {
            company.setUnofficialName(updated.getUnofficialName());
            company.setDescription(updated.getDescription());
            company.setIndustryType(updated.getIndustryType());
            company.setCompanySize(updated.getCompanySize());
            company.setHeadquarters(updated.getHeadquarters());
            company.setWebsiteUrl(updated.getWebsiteUrl());
            company.setFoundationYear(updated.getFoundationYear());
            company.setEmail(updated.getEmail());
            company.setPhone(updated.getPhone());
            company.setLinkedin(updated.getLinkedin());
            company.setFacebook(updated.getFacebook());
            company.setTwitter(updated.getTwitter());
            company.setGoogleMapsEmbed(updated.getGoogleMapsEmbed());
            company.setHiringProcess(updated.getHiringProcess());
            company.setBenefits(updated.getBenefits());
            company.setCulture(updated.getCulture());
            company.setVerified(updated.getVerified());
            company.setAwards(updated.getAwards());
            company.setCareerPageLink(updated.getCareerPageLink());
            company.setTestimonials(updated.getTestimonials());
            company.setSeoUrl(updated.getSeoUrl());
            company.setHrContact(updated.getHrContact());
            company.setUpdatedAt(new java.util.Date());
            companyDAO.update(company);
            return company;
        }
        return null;     }

    @Override
    public void deleteCompany(Long id, String ownerEmail) {
        Company company = companyDAO.getById(id);
        if(company != null && company.getOwnerEmail().equals(ownerEmail))
            companyDAO.delete(company);
    }

    @Override
    public Company getCompany(Long id) { return companyDAO.getById(id); }

    @Override
    public List<Company> getAllCompanies() { return companyDAO.getAll(); }
    
    @Override
    public Company getCompanyByOwnerEmail(String email) {
        return companyDAO.getByOwnerEmail(email);
    }

    @Override
    public void rateCompany(Long companyId, double rating) {
        Company company = companyDAO.getById(companyId);
        if (company != null) {
            if (rating > 5) rating = 5;
            if (rating < 0) rating = 0;

            double totalPoints = company.getTotalRating() * company.getTotalVotes();
            company.setTotalVotes(company.getTotalVotes() + 1);
            company.setTotalRating((totalPoints + rating) / company.getTotalVotes());
            companyDAO.update(company);
        }
    }


}
