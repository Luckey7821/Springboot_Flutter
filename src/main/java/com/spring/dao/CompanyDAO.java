package com.spring.dao;

import com.spring.model.Company;
import java.util.List;

public interface CompanyDAO {
    void save(Company company);
    void update(Company company);
    void delete(Company company);
    Company getById(Long id);
    List<Company> getAll();
    Company getByOwnerEmail(String email);
}
