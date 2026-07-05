package com.smarterp.smarterp.controller;

import com.smarterp.smarterp.entity.Sale;
import com.smarterp.smarterp.entity.StockItem;
import com.smarterp.smarterp.repository.SaleRepository;
import com.smarterp.smarterp.repository.StockItemRepository;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/sales")
@CrossOrigin("*")
public class SaleController {

    private final SaleRepository saleRepository;
    private final StockItemRepository stockItemRepository;

    public SaleController(SaleRepository saleRepository,
                          StockItemRepository stockItemRepository) {
        this.saleRepository = saleRepository;
        this.stockItemRepository = stockItemRepository;
    }

    @GetMapping
    public List<Sale> getAllSales() {
        return saleRepository.findAll();
    }

    @PostMapping
    public Sale saveSale(@RequestBody Sale sale) {

        StockItem item = stockItemRepository.findById(sale.getItemId())
                .orElseThrow();

        if (item.getQuantity() < sale.getQuantity()) {
            throw new RuntimeException("Not enough stock available!");
        }

        item.setQuantity(item.getQuantity() - sale.getQuantity());

        stockItemRepository.save(item);

        return saleRepository.save(sale);
    }
    @DeleteMapping("/{id}")
    public void deleteSale(@PathVariable Long id) {
        saleRepository.deleteById(id);
    }
    @PutMapping("/{id}")
    public Sale updateSale(@PathVariable Long id,
                           @RequestBody Sale sale) {

        sale.setId(id);

        return saleRepository.save(sale);
    }
}