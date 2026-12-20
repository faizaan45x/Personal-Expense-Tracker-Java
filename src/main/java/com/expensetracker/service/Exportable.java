package com.expensetracker.service;

import java.io.IOException;
import java.util.List;
import com.expensetracker.model.Expense;

public interface Exportable {
    void export(List<Expense> expenses, String filePath) throws IOException;
}