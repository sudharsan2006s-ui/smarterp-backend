package com.smarterp.smarterp.controller;

import com.smarterp.smarterp.entity.Supplier;
import com.smarterp.smarterp.repository.SupplierRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/suppliers")
@CrossOrigin("*")
public class SupplierController {
    private final SupplierRepository repository;
    public SupplierController(SupplierRepository repository){
        this.repository = repository;
    }
    @GetMapping
    public List<Supplier> getAllSuppliers(){
        return repository.findAll();
    }
    @PostMapping
    public Supplier saveSupplier(@RequestBody Supplier supplier){
        return repository.save(supplier);
    }
    @DeleteMapping("/{id}")
    public void deleteSupplier(@PathVariable Long id) {
        repository.deleteById(id);
    }
    @PutMapping("/{id}")
    public Supplier updateSupplier(@PathVariable Long id,
                                   @RequestBody Supplier supplier) {

        supplier.setId(id);

        return repository.save(supplier);
    }
}