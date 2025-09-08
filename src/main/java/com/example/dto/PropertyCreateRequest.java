package com.example.dto;

import java.math.BigDecimal;

public class PropertyCreateRequest {
    private String title;
    private String description;
    private BigDecimal rent;
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public BigDecimal getRent() {
		return rent;
	}
	public void setRent(BigDecimal rent) {
		this.rent = rent;
	}
	public PropertyCreateRequest(String title, String description, BigDecimal rent) {
		super();
		this.title = title;
		this.description = description;
		this.rent = rent;
	}

    // getters & setters
}