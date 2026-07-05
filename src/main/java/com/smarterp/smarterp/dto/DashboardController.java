package com.smarterp.smarterp.dto;

import com.smarterp.smarterp.dto.DashboardResponse;
import com.smarterp.smarterp.repository.CustomerRepository;
import com.smarterp.smarterp.repository.SupplierRepository;
import com.smarterp.smarterp.repository.StockItemRepository;
import com.smarterp.smarterp.repository.PurchaseRepository;
import com.smarterp.smarterp.repository.SaleRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin("*")
public class DashboardController {

    private final CustomerRepository customerRepository;
    private final SupplierRepository supplierRepository;
    private final StockItemRepository stockItemRepository;
    private final PurchaseRepository purchaseRepository;
    private final SaleRepository saleRepository;

    public DashboardController(CustomerRepository customerRepository,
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
    public DashboardResponse getDashboard() {

        DashboardResponse response = new DashboardResponse();

        response.setTotalCustomers(customerRepository.count());
        response.setTotalSuppliers(supplierRepository.count());
        response.setTotalItems(stockItemRepository.count());
        response.setTotalPurchases(purchaseRepository.count());
        response.setTotalSales(saleRepository.count());

        return response;
    }
}