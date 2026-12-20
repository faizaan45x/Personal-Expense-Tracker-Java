package com.expensetracker.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Expense extends BaseRecord implements Comparable<Expense> {
    private BigDecimal amount;
    private String category;
    private LocalDate date;

    public Expense() {
        super();
    }

    public Expense(int id, BigDecimal amount, String category,
                   String description, LocalDate date) {
        super(id, description);
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public Expense(BigDecimal amount, String category,
                   String description, LocalDate date) {
        this(0, amount, category, description, date);
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    @Override
    public String getSummary() {
        return category + " - " + amount + " - " + date;
    }

    @Override
    public int compareTo(Expense other) {
        return this.date.compareTo(other.date);
    }

    @Override
    public String toString() {
        return getSummary();
    }
}