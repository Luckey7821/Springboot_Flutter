package com.spring.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dao.PlanDAO;
import com.spring.dao.SubscriptionDAO;
import com.spring.model.Plan;
import com.spring.model.Subscription;
import com.spring.service.SubscriptionService;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class SubscriptionServiceImpl implements SubscriptionService {

    private final SubscriptionDAO subscriptionDAO;
    private final PlanDAO planDAO;

    public SubscriptionServiceImpl(SubscriptionDAO subscriptionDAO, PlanDAO planDAO) {
        this.subscriptionDAO = subscriptionDAO;
        this.planDAO = planDAO;
    }

    @Override
    public Subscription subscribe(Long userId, Long planId) {
        Plan plan = planDAO.findById(planId);
        if (plan == null) {
            throw new RuntimeException("Plan not found");
        }

        LocalDateTime start = LocalDateTime.now();
        LocalDateTime end = start.plusDays(plan.getDurationDays());

        Subscription subscription = new Subscription(userId, planId, start, end, true);
        return subscriptionDAO.save(subscription);
    }

    @Override
    public List<Subscription> getUserSubscriptions(Long userId) {
        return subscriptionDAO.findByUserId(userId);
    }
}
