package com.example.expensetracker.model;

public class Expense {

    private String date;
    private String description;
    private double amount;

    public Expense() {}

    public Expense(String date, String description, double amount) {
        this.date = date;
        this.description = description;
        this.amount = amount;
    }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    @Override
    public String toString() {
        return "Expense(date=" + date + ", description=" + description + ", amount=" + amount + ")";
    }
}


