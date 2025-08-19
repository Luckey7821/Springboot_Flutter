package com.spring.dao.impl;

import com.spring.dao.CompanyProfileDAO;
import com.spring.model.CompanyProfile;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
@Transactional
public class CompanyProfileDAOImpl implements CompanyProfileDAO {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public CompanyProfile save(CompanyProfile profile) {
        entityManager.persist(profile);
        return profile;
    }

    @Override
    public CompanyProfile update(CompanyProfile profile) {
        return entityManager.merge(profile);
    }

    @Override
    public void delete(Long id) {
        CompanyProfile profile = entityManager.find(CompanyProfile.class, id);
        if (profile != null) {
            entityManager.remove(profile);
        }
    }

    @Override
    public CompanyProfile findById(Long id) {
        return entityManager.find(CompanyProfile.class, id);
    }

    @Override
    public CompanyProfile findByEmail(String email) {
        String query = "SELECT c FROM CompanyProfile c WHERE c.email = :email";
        List<CompanyProfile> list = entityManager
            .createQuery(query, CompanyProfile.class)
            .setParameter("email", email)
            .getResultList();
        return list.isEmpty() ? null : list.get(0);
    }

    @Override
    public List<CompanyProfile> findAll() {
        return entityManager.createQuery("FROM CompanyProfile", CompanyProfile.class).getResultList();
    }
}
