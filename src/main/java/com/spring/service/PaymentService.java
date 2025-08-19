package com.spring.service;

import java.util.List;

import com.spring.model.Payment;

public interface PaymentService {
    void savePayment(Payment payment);
    List<Payment> getPaymentsByUserEmail(String email);
    List<Payment> getAllPayments();
}