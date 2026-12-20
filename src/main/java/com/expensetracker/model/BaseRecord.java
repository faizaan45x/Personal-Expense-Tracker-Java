package com.expensetracker.model;

public abstract class BaseRecord {
    protected int id;
    protected String description;

    public BaseRecord() {
    }

    public BaseRecord(int id, String description) {
        this.id = id;
        this.description = description;
    }

    public abstract String getSummary();

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }
}