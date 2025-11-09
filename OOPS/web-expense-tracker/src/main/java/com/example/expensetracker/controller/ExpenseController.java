package com.example.expensetracker.controller;

import com.example.expensetracker.model.Expense;
import com.example.expensetracker.service.ExpenseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/expenses")
@CrossOrigin
public class ExpenseController {
    private final ExpenseService service;

    public ExpenseController(ExpenseService service) {
        this.service = service;
    }

    @GetMapping
    public List<Expense> list() {
        return service.list();
    }

    @PostMapping
    public ResponseEntity<Void> add(@RequestBody Expense expense) {
        service.add(expense);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/total")
    public Map<String, Double> total() {
        return Map.of("total", service.total());
    }

    @PostMapping("/save")
    public ResponseEntity<Void> save() {
        service.save();
        return ResponseEntity.ok().build();
    }
}


