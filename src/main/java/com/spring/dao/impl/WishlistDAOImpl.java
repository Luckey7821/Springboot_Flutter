package com.spring.dao.impl;

import com.spring.dao.WishlistDAO;
import com.spring.model.WishlistItem;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;

@Repository
@Transactional
public class WishlistDAOImpl implements WishlistDAO {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public WishlistItem save(WishlistItem item) {
        entityManager.persist(item);
        return item;
    }

    @Override
    public List<WishlistItem> findByEmail(String email) {
        return entityManager.createQuery("FROM WishlistItem w WHERE w.email = :email", WishlistItem.class)
                .setParameter("email", email)
                .getResultList();
    }

    @Override
    public void deleteById(Long id) {
        WishlistItem item = entityManager.find(WishlistItem.class, id);
        if (item != null) {
            entityManager.remove(item);
        }
    }
    
    @Override
    public long countByEmail(String email) { // for count wishlist
        return entityManager.createQuery("SELECT COUNT(w) FROM WishlistItem w WHERE w.email = :email", Long.class)
                .setParameter("email", email)
                .getSingleResult();
    }
}
