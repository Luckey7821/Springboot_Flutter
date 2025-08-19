package com.spring.dao.impl;

import com.spring.dao.CvDAO;
import com.spring.model.CV;
import org.springframework.stereotype.Repository;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Repository
@Transactional
public class CvDAOImpl implements CvDAO {

    @PersistenceContext
    private EntityManager em;

    @Override
    public CV save(CV cv) {
        em.persist(cv);
        return cv;
    }

    @Override
    public CV update(CV cv) {
        return em.merge(cv);
    }

    @Override
    public void delete(Long id) {
        CV cv = em.find(CV.class, id);
        if (cv != null) em.remove(cv);
    }

    @Override
    public CV findById(Long id) {
        return em.find(CV.class, id);
    }

    @Override
    public List<CV> findByUserEmail(String email) {
        return em.createQuery("SELECT c FROM CV c WHERE c.jobseekerEmail = :email", CV.class)
                 .setParameter("email", email)
                 .getResultList();
    }

    @Override
    public List<CV> findRecent(int days) {
        LocalDateTime cutoff = LocalDateTime.now().minusDays(days);
        return em.createQuery("SELECT c FROM CV c WHERE c.createdAt >= :cutoff", CV.class)
                 .setParameter("cutoff", cutoff)
                 .getResultList();
    }

    @Override
    public List<CV> findAll() {
        return em.createQuery("SELECT c FROM CV c ORDER BY c.createdAt DESC", CV.class)
                 .getResultList();
    }
}
