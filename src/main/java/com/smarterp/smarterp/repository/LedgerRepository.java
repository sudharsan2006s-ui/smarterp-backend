package com.smarterp.smarterp.repository;

import com.smarterp.smarterp.entity.Ledger;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LedgerRepository extends JpaRepository<Ledger, Long> {
}