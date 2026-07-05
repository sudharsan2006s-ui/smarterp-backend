package com.smarterp.smarterp.controller;

import com.smarterp.smarterp.entity.Company;
import com.smarterp.smarterp.repository.CompanyRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/companies")
@CrossOrigin("*")
public class CompanyController {

    private final CompanyRepository repository;

    public CompanyController(CompanyRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Company> getAllCompanies() {
        return repository.findAll();
    }

    @PostMapping
    public Company saveCompany(@RequestBody Company company) {
        return repository.save(company);
    }

    @PutMapping("/{id}")
    public Company updateCompany(@PathVariable Long id, @RequestBody Company company) {
        company.setId(id);
        return repository.save(company);
    }

    @DeleteMapping("/{id}")
    public void deleteCompany(@PathVariable Long id) {
        repository.deleteById(id);
    }
}