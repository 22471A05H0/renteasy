package com.example.service;

import com.example.model.*;
import com.example.repository.PaymentRepository;
import com.example.repository.PropertyRepository;
import com.example.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class PaymentService {
    private final PaymentRepository paymentRepo;
    private final PropertyRepository propertyRepo;
    private final UserRepository userRepo;

    public PaymentService(PaymentRepository paymentRepo,
                          PropertyRepository propertyRepo,
                          UserRepository userRepo) {
        this.paymentRepo = paymentRepo;
        this.propertyRepo = propertyRepo;
        this.userRepo = userRepo;
    }

    public Payment makePayment(Long tenantId, Long propertyId, BigDecimal amount) {
        User tenant = userRepo.findById(tenantId)
                .orElseThrow(() -> new RuntimeException("Tenant not found"));
        Property property = propertyRepo.findById(propertyId)
                .orElseThrow(() -> new RuntimeException("Property not found"));

        Payment payment = new Payment();
        payment.setTenant(tenant);
        payment.setProperty(property);
        payment.setAmount(amount);
        payment.setPaymentDate(LocalDate.now());
        payment.setStatus(PaymentStatus.PAID);

        return paymentRepo.save(payment);
    }

    public List<Payment> getTenantPayments(Long tenantId) {
        return paymentRepo.findByTenantId(tenantId);
    }
}