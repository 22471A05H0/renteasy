package com.example.controller;

import com.example.dto.*;
import com.example.service.PropertyService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/properties")
public class PropertyController {

    private final PropertyService propertyService;
    public PropertyController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    @PostMapping("/{landlordId}")
    public PropertyResponse addProperty(@PathVariable Long landlordId,
                                        @RequestBody PropertyCreateRequest request) {
        return propertyService.addProperty(landlordId, request);
    }

    @GetMapping("/available")
    public List<PropertyResponse> getAvailableProperties() {
        return propertyService.listAvailableProperties();
    }
}
