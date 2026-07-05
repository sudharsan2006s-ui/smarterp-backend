package com.smarterp.smarterp.repository;

import com.smarterp.smarterp.entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
}