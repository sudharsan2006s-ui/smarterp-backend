package com.smarterp.smarterp.controller;

import com.smarterp.smarterp.entity.StockItem;
import com.smarterp.smarterp.repository.StockItemRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stock-items")
@CrossOrigin("*")
public class StockItemController {

    private final StockItemRepository repository;

    public StockItemController(StockItemRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<StockItem> getAllItems() {
        return repository.findAll();
    }

    @PostMapping
    public StockItem saveItem(@RequestBody StockItem item) {
        return repository.save(item);
    }
    @DeleteMapping("/{id}")
    public void deleteStockItem(@PathVariable Long id) {
        repository.deleteById(id);
    }
    @PutMapping("/{id}")
    public StockItem updateStockItem(@PathVariable Long id,
                                     @RequestBody StockItem stockItem) {

        stockItem.setId(id);

        return repository.save(stockItem);
    }
}