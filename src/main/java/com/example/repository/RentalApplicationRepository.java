package com.example.repository;

import com.example.model.RentalApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RentalApplicationRepository extends JpaRepository<RentalApplication, Long> {
    List<RentalApplication> findByTenantId(Long tenantId);
}