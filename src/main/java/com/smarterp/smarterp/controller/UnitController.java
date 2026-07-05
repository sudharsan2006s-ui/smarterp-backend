package com.smarterp.smarterp.controller;

import com.smarterp.smarterp.entity.Unit;
import com.smarterp.smarterp.repository.UnitRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/units")
@CrossOrigin("*")
public class UnitController {

    private final UnitRepository repository;

    public UnitController(UnitRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Unit> getAllUnits() {
        return repository.findAll();
    }

    @PostMapping
    public Unit saveUnit(@RequestBody Unit unit) {
        return repository.save(unit);
    }

    @PutMapping("/{id}")
    public Unit updateUnit(@PathVariable Long id, @RequestBody Unit unit) {
        unit.setId(id);
        return repository.save(unit);
    }

    @DeleteMapping("/{id}")
    public void deleteUnit(@PathVariable Long id) {
        repository.deleteById(id);
    }
}