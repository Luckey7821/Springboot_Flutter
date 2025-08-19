package com.spring.dao.impl;

import org.springframework.stereotype.Repository;

import com.spring.dao.CompanyDAO;
import com.spring.model.Company;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;
import javax.persistence.NoResultException; 
import com.spring.dao.CompanyDAO;
import com.spring.model.Company;

import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class CompanyDAOImpl implements CompanyDAO {

    @PersistenceContext
    private EntityManager em;

    @Override
    public void save(Company company) { em.persist(company); }

    @Override
    public void update(Company company) { em.merge(company); }

    @Override
    public void delete(Company company) { em.remove(em.contains(company) ? company : em.merge(company)); }

    @Override
    public Company getById(Long id) { return em.find(Company.class, id); }

    @Override
    public List<Company> getAll() { return em.createQuery("FROM Company", Company.class).getResultList(); }

    @Override
    public Company getByOwnerEmail(String email) {
        try {
            return em.createQuery("FROM Company c WHERE c.ownerEmail = :email", Company.class)
                     .setParameter("email", email)
                     .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}