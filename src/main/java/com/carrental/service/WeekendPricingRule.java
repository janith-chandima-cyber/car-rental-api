package com.carrental.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import java.time.DayOfWeek;
import java.time.LocalDate;

@Component
@ConditionalOnProperty(name = "pricing.rule", havingValue = "weekend")
public class WeekendPricingRule implements PricingRule {
    private final double surchargeRate;
    public WeekendPricingRule(@Value("${weekend.surcharge.rate:0.20}") double surchargeRate) {
        this.surchargeRate = surchargeRate;
    }
    @Override
    public double apply(double basePrice, LocalDate startDate, LocalDate endDate) {
        boolean includesWeekend = startDate.datesUntil(endDate)
                .anyMatch(d -> d.getDayOfWeek() == DayOfWeek.SATURDAY || d.getDayOfWeek() == DayOfWeek.SUNDAY);
        return includesWeekend ? basePrice * (1.0 + surchargeRate) : basePrice;
    }
    @Override public String getRuleName() { return "WEEKEND_SURCHARGE"; }
}
