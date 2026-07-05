package com.smarterp.smarterp.controller;

import com.smarterp.smarterp.entity.Customer;
import com.smarterp.smarterp.repository.CustomerRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin("*")
public class CustomerController {
    private final CustomerRepository repository;
    public CustomerController(CustomerRepository repository){
        this.repository = repository;
    }
    @GetMapping
    public List<Customer> getAllCustomers(){
        return repository.findAll();
    }
    @PostMapping
    public Customer saveCustomer(@RequestBody Customer customer){
        return repository.save(customer);
    }
    @DeleteMapping("/{id}")
    public void deleteCustomer(@PathVariable Long id) {
        repository.deleteById(id);
    }
    @PutMapping("/{id}")
    public Customer updateCustomer(@PathVariable Long id, @RequestBody Customer customer) {

        customer.setId(id);

        return repository.save(customer);
    }
}
