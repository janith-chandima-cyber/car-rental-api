package com.carrental.controller;

import com.carrental.service.LoyaltyService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/loyalty")
public class LoyaltyController {
    private final LoyaltyService service;
    public LoyaltyController(LoyaltyService service) { this.service = service; }

    @Operation(summary = "Get customer loyalty tier and total spend (Personal Extension F9)")
    @GetMapping("/{customerId}")
    public ResponseEntity<Map<String, Object>> loyalty(@PathVariable String customerId) {
        return ResponseEntity.ok(service.getCustomerLoyalty(customerId));
    }
}