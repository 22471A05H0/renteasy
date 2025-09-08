package com.example.dto;

import com.example.model.PropertyStatus;

import java.math.BigDecimal;

public class PropertyResponse {
    private Long id;
    private String title;
    private String description;
    private BigDecimal rent;
    private PropertyStatus status;
    private Long landlordId;

    public PropertyResponse(Long id, String title, String description,
                            BigDecimal rent, PropertyStatus status, Long landlordId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.rent = rent;
        this.status = status;
        this.landlordId = landlordId;
    }

	public Long getId() {
		return id;
	}

	public String getTitle() {
		return title;
	}

	public String getDescription() {
		return description;
	}

	public BigDecimal getRent() {
		return rent;
	}

	public PropertyStatus getStatus() {
		return status;
	}

	public Long getLandlordId() {
		return landlordId;
	}

    // getters
}