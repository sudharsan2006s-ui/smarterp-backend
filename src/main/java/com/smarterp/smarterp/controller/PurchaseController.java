package com.smarterp.smarterp.controller;
import com.smarterp.smarterp.entity.Purchase;
import com.smarterp.smarterp.entity.StockItem;
import com.smarterp.smarterp.repository.PurchaseRepository;
import com.smarterp.smarterp.repository.StockItemRepository;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/purchases")
@CrossOrigin("*")
public class PurchaseController {

    private final PurchaseRepository purchaseRepository;
    private final StockItemRepository stockItemRepository;

    public PurchaseController(
            PurchaseRepository purchaseRepository,
            StockItemRepository stockItemRepository) {

        this.purchaseRepository = purchaseRepository;
        this.stockItemRepository = stockItemRepository;
    }

    @GetMapping
    public List<Purchase> getAll() {
        return purchaseRepository.findAll();
    }

    @PostMapping
    public Purchase save(@RequestBody Purchase purchase) {

        StockItem item =
                stockItemRepository.findById(
                        purchase.getItemId()).orElseThrow();

        item.setQuantity(
                item.getQuantity() + purchase.getQuantity());

        stockItemRepository.save(item);

        return purchaseRepository.save(purchase);
    }
    @DeleteMapping("/{id}")
    public void deletePurchase(@PathVariable Long id) {
        purchaseRepository.deleteById(id);
    }
    @PutMapping("/{id}")
    public Purchase updatePurchase(@PathVariable Long id,
                                   @RequestBody Purchase purchase) {

        purchase.setId(id);

        return purchaseRepository.save(purchase);
    }
}