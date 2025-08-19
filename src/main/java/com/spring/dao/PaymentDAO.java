package com.spring.dao;

import java.util.List;

import com.spring.model.Payment;

public interface PaymentDAO {
    void save(Payment payment);
    List<Payment> findByUserEmail(String email);
    List<Payment> findAll();
}