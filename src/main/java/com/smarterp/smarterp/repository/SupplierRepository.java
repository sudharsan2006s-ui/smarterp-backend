package com.smarterp.smarterp.repository;

import com.smarterp.smarterp.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplierRepository extends JpaRepository<Supplier, Long> {
}