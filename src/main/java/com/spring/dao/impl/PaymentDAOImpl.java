package com.spring.dao.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dao.PaymentDAO;
import com.spring.model.Payment;

@Repository
@Transactional
public class PaymentDAOImpl implements PaymentDAO {
	 private List<Payment> payments = new ArrayList<>();

	    @Override
	    public void save(Payment payment) {
	        payment.setId((long) (payments.size() + 1)); // simple ID gen
	        payments.add(payment);
	    }

	    @Override
	    public List<Payment> findByUserEmail(String email) {
	        return payments.stream()
	            .filter(p -> p.getUserEmail().equals(email))
	            .collect(Collectors.toList());
	    }

	    @Override
	    public List<Payment> findAll() {
	        return payments;
	    }
   
}