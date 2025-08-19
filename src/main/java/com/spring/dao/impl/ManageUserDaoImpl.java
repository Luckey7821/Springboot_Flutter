package com.spring.dao.impl;

import org.springframework.stereotype.Repository;

import com.spring.dao.ManageUserDao;
import com.spring.model.ManageUser;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
public class ManageUserDaoImpl implements ManageUserDao {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<ManageUser> findAll() {
        return entityManager.createQuery("FROM ManageUser", ManageUser.class).getResultList();
    }

    @Override
    public ManageUser findById(Long id) {
        return entityManager.find(ManageUser.class, id);
    }

    @Override
    public ManageUser save(ManageUser user) {
        if (user.getId() == null) {
            entityManager.persist(user);
            return user;
        } else {
            return entityManager.merge(user);
        }
    }

    @Override
    public void deleteById(Long id) {
        ManageUser user = findById(id);
        if (user != null) {
            entityManager.remove(user);
        }
    }
}
