package com.carrental.service;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
@ConditionalOnProperty(name = "pricing.rule", havingValue = "standard", matchIfMissing = true)
public class StandardPricingRule implements PricingRule {
    @Override public double apply(double basePrice, LocalDate startDate, LocalDate endDate) { return basePrice; }
    @Override public String getRuleName() { return "STANDARD"; }
}
