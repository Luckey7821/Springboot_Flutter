package com.spring.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dao.PaymentDAO;
import com.spring.model.Payment;
import com.spring.service.PaymentService;

@Service
@Transactional
public class PaymentServiceImpl implements PaymentService {

    private final PaymentDAO paymentDAO;

    public PaymentServiceImpl(PaymentDAO paymentDAO) {
        this.paymentDAO = paymentDAO;
    }

    @Override
    public void savePayment(Payment payment) {
        paymentDAO.save(payment);
    }

    @Override
    public List<Payment> getPaymentsByUserEmail(String email) {
        return paymentDAO.findByUserEmail(email);
    }

    @Override
    public List<Payment> getAllPayments() {
        return paymentDAO.findAll();
    }
}