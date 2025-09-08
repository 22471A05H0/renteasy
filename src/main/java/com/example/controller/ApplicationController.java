package com.example.controller;

import com.example.model.RentalApplication;
import com.example.service.ApplicationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final ApplicationService appService;
    public ApplicationController(ApplicationService appService) {
        this.appService = appService;
    }

    @PostMapping("/{tenantId}/{propertyId}")
    public RentalApplication apply(@PathVariable Long tenantId,
                                   @PathVariable Long propertyId) {
        return appService.applyForRental(tenantId, propertyId);
    }

    @PutMapping("/{applicationId}/approve")
    public RentalApplication approve(@PathVariable Long applicationId) {
        return appService.approveApplication(applicationId);
    }

    @GetMapping("/tenant/{tenantId}")
    public List<RentalApplication> getTenantApplications(@PathVariable Long tenantId) {
        return appService.getTenantApplications(tenantId);
    }
}