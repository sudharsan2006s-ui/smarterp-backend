package com.smarterp.smarterp.controller;


import com.smarterp.smarterp.entity.Invoice;
import com.smarterp.smarterp.repository.InvoiceRepository;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/invoices")
@CrossOrigin("*")
public class InvoiceController {

    private final InvoiceRepository repository;

    public InvoiceController(InvoiceRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Invoice> getAllInvoices() {
        return repository.findAll();
    }

    @PostMapping
    public Invoice saveInvoice(@RequestBody Invoice invoice) {
        return repository.save(invoice);
    }
}