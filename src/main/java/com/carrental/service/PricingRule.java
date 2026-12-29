package com.carrental.service;

import java.time.LocalDate;

public interface PricingRule {
    double apply(double basePrice, LocalDate startDate, LocalDate endDate);
    String getRuleName();
}
