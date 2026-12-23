package com.carrental.model;

import java.time.LocalDateTime;

public class Payment extends BaseEntity {

    private String rentalId;
    private double amount;
    private String paymentMethod; // CARD, CASH, BANK_TRANSFER
    private String status;        // COMPLETED, PENDING, FAILED
    private LocalDateTime paidAt;

    public Payment(String id, String rentalId, double amount, String paymentMethod) {
        super(id);
        this.rentalId = rentalId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.status = "COMPLETED";
        this.paidAt = LocalDateTime.now();
    }

    public String getRentalId() {
        return rentalId;
    }

    public void setRentalId(String rentalId) {
        this.rentalId = rentalId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getPaidAt() {
        return paidAt;
    }

    public void setPaidAt(LocalDateTime paidAt) {
        this.paidAt = paidAt;
    }
}
