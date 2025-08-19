package com.spring.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.model.Payment;
import com.spring.service.PaymentService;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "http://localhost:4200")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    // Save new payment
    @PostMapping("/make")
    public String makePayment(@RequestBody PaymentRequest request) {
        Payment payment = new Payment();
        payment.setUserEmail(request.getUserEmail());
        payment.setOfferName(request.getOfferName());
        payment.setPaymentMethod(request.getPaymentMethod());
        payment.setPaymentDate(LocalDateTime.now());
        payment.setSuccess(true); // assuming success for example

        paymentService.savePayment(payment);
        return "Payment saved successfully!";
    }

    // Get payments by user email
    @GetMapping("/{userEmail}")
    public List<Payment> getPaymentsByUser(@PathVariable String userEmail) {
        return paymentService.getPaymentsByUserEmail(userEmail);
    }

    // Get all payments (admin)
    @GetMapping
    public List<Payment> getAllPayments() {
        return paymentService.getAllPayments();
    }
}

// DTO class for payment requests
class PaymentRequest {
    private String userEmail;
    private String offerName;
    private String paymentMethod;

    public String getUserEmail() {
        return userEmail;
    }
    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getOfferName() {
        return offerName;
    }
    public void setOfferName(String offerName) {
        this.offerName = offerName;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
}
