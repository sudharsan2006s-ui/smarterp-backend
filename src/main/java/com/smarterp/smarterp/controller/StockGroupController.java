package com.smarterp.smarterp.controller;

import com.smarterp.smarterp.entity.StockGroup;
import com.smarterp.smarterp.repository.StockGroupRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stock-groups")
@CrossOrigin("*")
public class StockGroupController {

    private final StockGroupRepository repository;

    public StockGroupController(StockGroupRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<StockGroup> getAllStockGroups() {
        return repository.findAll();
    }

    @PostMapping
    public StockGroup saveStockGroup(@RequestBody StockGroup stockGroup) {
        return repository.save(stockGroup);
    }

    @PutMapping("/{id}")
    public StockGroup updateStockGroup(@PathVariable Long id, @RequestBody StockGroup stockGroup) {
        stockGroup.setId(id);
        return repository.save(stockGroup);
    }

    @DeleteMapping("/{id}")
    public void deleteStockGroup(@PathVariable Long id) {
        repository.deleteById(id);
    }
}