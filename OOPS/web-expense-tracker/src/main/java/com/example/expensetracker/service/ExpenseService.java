package com.example.expensetracker.service;

import com.example.expensetracker.model.Expense;
import com.example.expensetracker.storage.ExpenseStorage;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class ExpenseService {
    private final List<Expense> expenses = Collections.synchronizedList(new ArrayList<>());
    private final ExpenseStorage storage = new ExpenseStorage("expenses.txt");

    public ExpenseService() {
        expenses.addAll(storage.loadExpenses());
    }

    public List<Expense> list() {
        return new ArrayList<>(expenses);
    }

    public void add(Expense expense) {
        expenses.add(expense);
    }

    public double total() {
        double sum = 0.0;
        for (Expense e : expenses) {
            sum += e.getAmount();
        }
        return sum;
    }

    public void save() {
        storage.saveExpenses(expenses);
    }
}


