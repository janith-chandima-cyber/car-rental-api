package com.carrental.service;

import com.carrental.model.Payment;
import com.carrental.model.Rental;
import com.carrental.repository.PaymentRepository;
import com.carrental.repository.RentalRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
public class PaymentService {

    private static final Set<String> ALLOWED_METHODS = Set.of("CARD", "CASH", "BANK_TRANSFER");

    private final PaymentRepository paymentRepository;
    private final RentalRepository rentalRepository;

    public PaymentService(PaymentRepository paymentRepository, RentalRepository rentalRepository) {
        this.paymentRepository = paymentRepository;
        this.rentalRepository = rentalRepository;
    }

    public Payment processPayment(String rentalId, double amount, String paymentMethod) {
        Rental rental = rentalRepository.findById(rentalId)
                .orElseThrow(() -> new IllegalArgumentException("Rental not found with id: " + rentalId));

        if (amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than zero");
        }

        String normalizedMethod = paymentMethod == null ? "" : paymentMethod.trim().toUpperCase();
        if (!ALLOWED_METHODS.contains(normalizedMethod)) {
            throw new IllegalArgumentException("Invalid payment method. Allowed: " + ALLOWED_METHODS);
        }

        String paymentId = "P-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Payment payment = new Payment(paymentId, rental.getId(), amount, normalizedMethod);

        return paymentRepository.save(payment);
    }

    public Payment getPaymentById(String id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Payment not found with id: " + id));
    }

    public List<Payment> getPaymentsByRental(String rentalId) {
        return paymentRepository.findByRentalId(rentalId);
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }
}
