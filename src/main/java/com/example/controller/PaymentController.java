package com.example.controller;

import com.example.model.Payment;
import com.example.service.PaymentService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;
    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/{tenantId}/{propertyId}")
    public Payment makePayment(@PathVariable Long tenantId,
                               @PathVariable Long propertyId,
                               @RequestParam BigDecimal amount) {
        return paymentService.makePayment(tenantId, propertyId, amount);
    }

    @GetMapping("/tenant/{tenantId}")
    public List<Payment> getTenantPayments(@PathVariable Long tenantId) {
        return paymentService.getTenantPayments(tenantId);
    }
}