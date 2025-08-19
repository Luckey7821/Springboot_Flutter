package com.spring.model;

import java.time.LocalDateTime;

public class Payment {
    private Long id;
    private String userEmail;
    private String offerName;
    private String paymentMethod;
    private LocalDateTime paymentDate;
    private boolean success;

    public Payment() {}

    public Payment(String userEmail, String offerName, String paymentMethod, LocalDateTime paymentDate, boolean success) {
        this.userEmail = userEmail;
        this.offerName = offerName;
        this.paymentMethod = paymentMethod;
        this.paymentDate = paymentDate;
        this.success = success;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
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
    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }
    public void setPaymentDate(LocalDateTime paymentDate) {
        this.paymentDate = paymentDate;
    }
    public boolean isSuccess() {
        return success;
    }
    public void setSuccess(boolean success) {
        this.success = success;
    }
}
