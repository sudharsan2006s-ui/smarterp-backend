package com.smarterp.smarterp.controller;

import com.smarterp.smarterp.repository.CustomerRepository;
import com.smarterp.smarterp.repository.SupplierRepository;
import com.smarterp.smarterp.repository.StockItemRepository;
import com.smarterp.smarterp.repository.PurchaseRepository;
import com.smarterp.smarterp.repository.SaleRepository;
import org.springframework.web.bind.annotation.*;

        import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin("*")
public class ReportController {

    private final CustomerRepository customerRepository;
    private final SupplierRepository supplierRepository;
    private final StockItemRepository stockItemRepository;
    private final PurchaseRepository purchaseRepository;
    private final SaleRepository saleRepository;

    public ReportController(CustomerRepository customerRepository,
                            SupplierRepository supplierRepository,
                            StockItemRepository stockItemRepository,
                            PurchaseRepository purchaseRepository,
                            SaleRepository saleRepository) {
        this.customerRepository = customerRepository;
        this.supplierRepository = supplierRepository;
        this.stockItemRepository = stockItemRepository;
        this.purchaseRepository = purchaseRepository;
        this.saleRepository = saleRepository;
    }

    @GetMapping
    public Map<String, Long> getReport() {

        Map<String, Long> report = new HashMap<>();

        report.put("Total Customers", customerRepository.count());
        report.put("Total Suppliers", supplierRepository.count());
        report.put("Total Items", stockItemRepository.count());
        report.put("Total Purchases", purchaseRepository.count());
        report.put("Total Sales", saleRepository.count());

        return report;
    }
}