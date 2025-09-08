package com.example.service;

import com.example.dto.*;
import com.example.model.*;
import com.example.repository.PropertyRepository;
import com.example.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PropertyService {
    private final PropertyRepository propertyRepo;
    private final UserRepository userRepo;

    public PropertyService(PropertyRepository propertyRepo, UserRepository userRepo) {
        this.propertyRepo = propertyRepo;
        this.userRepo = userRepo;
    }

    public PropertyResponse addProperty(Long landlordId, PropertyCreateRequest req) {
        User landlord = userRepo.findById(landlordId)
                .orElseThrow(() -> new RuntimeException("Landlord not found"));

        Property property = new Property(null, req.getTitle(), req.getDescription(),
                req.getRent(), PropertyStatus.AVAILABLE, landlord);

        propertyRepo.save(property);

        return new PropertyResponse(
                property.getId(), property.getTitle(), property.getDescription(),
                property.getRent(), property.getStatus(), landlord.getId()
        );
    }

    public List<PropertyResponse> listAvailableProperties() {
        return propertyRepo.findByStatus(PropertyStatus.AVAILABLE).stream()
                .map(p -> new PropertyResponse(
                        p.getId(), p.getTitle(), p.getDescription(), p.getRent(),
                        p.getStatus(), p.getLandlord().getId()
                ))
                .collect(Collectors.toList());
    }
}