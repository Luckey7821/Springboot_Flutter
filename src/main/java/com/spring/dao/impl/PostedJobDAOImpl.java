package com.spring.dao.impl;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import org.springframework.stereotype.Repository;

import com.spring.dao.PostedJobDAO;
import com.spring.model.PostedJob;

import java.util.List;

@Repository
@Transactional
public class PostedJobDAOImpl implements PostedJobDAO {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public PostedJob save(PostedJob job) {
        entityManager.persist(job);
        return job;
    }

    @Override
    public List<PostedJob> findAll() {
        return entityManager.createQuery("from PostedJob", PostedJob.class).getResultList();
    }
}