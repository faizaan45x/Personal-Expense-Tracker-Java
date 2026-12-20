package com.expensetracker.service;

import com.expensetracker.model.Expense;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class CsvExporter implements Exportable {

    @Override
    public void export(List<Expense> expenses, String filePath)
            throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(Path.of(filePath))) {
            writer.write("ID,Amount,Category,Description,Date");
            writer.newLine();

            for (Expense e : expenses) {
                String description = e.getDescription() == null
                    ? "" : e.getDescription().replace(",", " ");
                writer.write(e.getId() + "," + e.getAmount() + ","
                    + e.getCategory() + "," + description + "," + e.getDate());
                writer.newLine();
            }
        }
    }
}