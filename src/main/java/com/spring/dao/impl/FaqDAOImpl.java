package com.spring.dao.impl;


import javax.transaction.Transactional;


import javax.persistence.*;
import java.util.List;
import org.springframework.stereotype.Repository;

import com.spring.dao.FaqDAO;
import com.spring.model.Faq;

@Repository
@Transactional
public class FaqDAOImpl implements FaqDAO {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Faq> getAllFaqs() {
        return entityManager.createQuery("FROM Faq", Faq.class).getResultList();
    }

    @Override
    public List<Faq> getFaqsByRoleAndCategory(String roleType, String category, String keyword) {
        String ql = "FROM Faq f WHERE " +
                "(:roleType IS NULL OR f.roleType = :roleType) AND " +
                "(:category IS NULL OR f.category = :category) AND " +
                "(:keyword IS NULL OR LOWER(f.question) LIKE LOWER(CONCAT('%', :keyword, '%')))";
        return entityManager.createQuery(ql, Faq.class)
                .setParameter("roleType", roleType)
                .setParameter("category", category)
                .setParameter("keyword", keyword)
                .getResultList();
    }

    @Override
    public void saveFaq(Faq faq) {
        if (faq.getId() == null) {
            entityManager.persist(faq);
        } else {
            entityManager.merge(faq);
        }
    }

    @Override
    public Faq getFaqById(Long id) {
        return entityManager.find(Faq.class, id);
    }

    @Override
    public void deleteFaq(Long id) {
        Faq faq = entityManager.find(Faq.class, id);
        if (faq != null) {
            entityManager.remove(faq);
        }
    }
}
