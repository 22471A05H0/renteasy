package com.example.service;

import com.example.model.*;
import com.example.repository.PropertyRepository;
import com.example.repository.RentalApplicationRepository;
import com.example.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationService {
    private final RentalApplicationRepository appRepo;
    private final PropertyRepository propertyRepo;
    private final UserRepository userRepo;

    public ApplicationService(RentalApplicationRepository appRepo,
                              PropertyRepository propertyRepo,
                              UserRepository userRepo) {
        this.appRepo = appRepo;
        this.propertyRepo = propertyRepo;
        this.userRepo = userRepo;
    }

    public RentalApplication applyForRental(Long tenantId, Long propertyId) {
        User tenant = userRepo.findById(tenantId)
                .orElseThrow(() -> new RuntimeException("Tenant not found"));
        Property property = propertyRepo.findById(propertyId)
                .orElseThrow(() -> new RuntimeException("Property not found"));

        RentalApplication app = new RentalApplication();
        app.setTenant(tenant);
        app.setProperty(property);
        app.setStatus(ApplicationStatus.PENDING);

        return appRepo.save(app);
    }

    public RentalApplication approveApplication(Long appId) {
        RentalApplication app = appRepo.findById(appId)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        app.setStatus(ApplicationStatus.APPROVED);
        Property property = app.getProperty();
        property.setStatus(PropertyStatus.RENTED);

        return appRepo.save(app);
    }

    public List<RentalApplication> getTenantApplications(Long tenantId) {
        return appRepo.findByTenantId(tenantId);
    }
}