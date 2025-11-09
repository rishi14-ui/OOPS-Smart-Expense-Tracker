package com.example.expensetracker.storage;

import com.example.expensetracker.model.Expense;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class ExpenseStorage {
    private final String filename;

    public ExpenseStorage(String filename) {
        this.filename = filename;
    }

    public void saveExpenses(List<Expense> expenses) {
        try (PrintWriter out = new PrintWriter(new FileWriter(filename))) {
            for (Expense e : expenses) {
                out.println(e.getDate() + "," + e.getDescription() + "," + e.getAmount());
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public ArrayList<Expense> loadExpenses() {
        ArrayList<Expense> expenses = new ArrayList<>();
        try (BufferedReader in = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = in.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    try {
                        expenses.add(new Expense(parts[0], parts[1], Double.parseDouble(parts[2])));
                    } catch (NumberFormatException nfe) {
                        // skip malformed amount lines
                    }
                }
            }
        } catch (IOException ex) {
            // File may not exist initially; ignore
        }
        return expenses;
    }
}


