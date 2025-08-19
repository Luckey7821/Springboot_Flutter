package com.spring.dao;
import java.util.List;

import com.spring.model.Subscription;

public interface SubscriptionDAO {
    Subscription save(Subscription subscription);
    Subscription findById(Long id);
    List<Subscription> findByUserId(Long userId);
}