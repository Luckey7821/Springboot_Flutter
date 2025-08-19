package com.spring.service;

import java.util.List;

import com.spring.model.Subscription;

public interface SubscriptionService {
    Subscription subscribe(Long userId, Long planId);
    List<Subscription> getUserSubscriptions(Long userId);
}