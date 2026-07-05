package com.smarterp.smarterp.controller;

import com.smarterp.smarterp.entity.Ledger;
import com.smarterp.smarterp.repository.LedgerRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ledgers")
@CrossOrigin("*")
public class LedgerController {

    private final LedgerRepository repository;

    public LedgerController(LedgerRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Ledger> getAllLedgers() {
        return repository.findAll();
    }

    @PostMapping
    public Ledger saveLedger(@RequestBody Ledger ledger) {
        return repository.save(ledger);
    }

    @PutMapping("/{id}")
    public Ledger updateLedger(@PathVariable Long id, @RequestBody Ledger ledger) {
        ledger.setId(id);
        return repository.save(ledger);
    }

    @DeleteMapping("/{id}")
    public void deleteLedger(@PathVariable Long id) {
        repository.deleteById(id);
    }
}