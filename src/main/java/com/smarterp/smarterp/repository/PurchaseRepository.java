package com.smarterp.smarterp.repository;

import com.smarterp.smarterp.entity.Purchase;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PurchaseRepository extends JpaRepository<Purchase, Long> {
}