package com.spring.dao.impl;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dao.SubscriptionDAO;
import com.spring.model.Subscription;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

@Repository
@Transactional
public class SubscriptionDAOImpl implements SubscriptionDAO {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Subscription save(Subscription subscription) {
        entityManager.persist(subscription);
        return subscription;
    }

    @Override
    public Subscription findById(Long id) {
        return entityManager.find(Subscription.class, id);
    }

    @Override
    public List<Subscription> findByUserId(Long userId) {
        return entityManager.createQuery("SELECT s FROM Subscription s WHERE s.userId = :userId", Subscription.class)
                .setParameter("userId", userId)
                .getResultList();
    }
}
