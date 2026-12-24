package com.carrental.repository;

import com.carrental.model.Payment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class PaymentRepository {

    private final Map<String, Payment> payments = new HashMap<>();

    public Payment save(Payment payment) {
        payments.put(payment.getId(), payment);
        return payment;
    }

    public Optional<Payment> findById(String id) {
        return Optional.ofNullable(payments.get(id));
    }

    public List<Payment> findByRentalId(String rentalId) {
        return payments.values().stream()
                .filter(p -> p.getRentalId().equals(rentalId))
                .collect(Collectors.toList());
    }

    public List<Payment> findByStatus(String status) {
        return payments.values().stream()
                .filter(p -> p.getStatus().equalsIgnoreCase(status))
                .collect(Collectors.toList());
    }

    public List<Payment> findAll() {
        return new ArrayList<>(payments.values());
    }

    public void deleteById(String id) {
        payments.remove(id);
    }

    public boolean existsById(String id) {
        return payments.containsKey(id);
    }
}
