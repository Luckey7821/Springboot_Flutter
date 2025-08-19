package com.spring.service;

import com.spring.model.Company;
import java.util.List;

public interface CompanyService {
    void createCompany(Company company);
    Company updateCompany(Long id, Company company, String ownerEmail);
    void deleteCompany(Long id, String ownerEmail);
    Company getCompany(Long id);
    List<Company> getAllCompanies();
    Company getCompanyByOwnerEmail(String email);
    void rateCompany(Long companyId, double rating);
//    boolean hasUserVoted(Long companyId, String userEmail);             // check vote
//    void addUserVote(Long companyId, String userEmail); 
}
