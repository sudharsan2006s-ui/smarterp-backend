package com.smarterp.smarterp.repository;

import com.smarterp.smarterp.entity.StockItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockItemRepository extends JpaRepository<StockItem, Long> {
}