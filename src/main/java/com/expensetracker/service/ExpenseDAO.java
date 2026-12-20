package com.expensetracker.service;

import com.expensetracker.database.DatabaseConnection;
import com.expensetracker.model.Expense;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExpenseDAO {

    public List<Expense> getAllExpenses() throws SQLException {
        List<Expense> expenses = new ArrayList<>();

        String sql = """
            SELECT e.expense_id, e.amount, c.category_name,
                   e.description, e.expense_date
            FROM expenses e
            JOIN categories c ON e.category_id = c.category_id
            ORDER BY e.expense_date DESC, e.expense_id DESC
            """;

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                expenses.add(new Expense(
                    rs.getInt("expense_id"),
                    rs.getBigDecimal("amount"),
                    rs.getString("category_name"),
                    rs.getString("description"),
                    rs.getDate("expense_date").toLocalDate()
                ));
            }
        }
        return expenses;
    }

    private int getCategoryId(Connection con, String category)
            throws SQLException {
        String sql = "SELECT category_id FROM categories WHERE category_name = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, category);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        throw new SQLException("Category not found: " + category);
    }

    public void addExpense(Expense expense) throws SQLException {
        String sql = """
            INSERT INTO expenses(amount, category_id, description, expense_date)
            VALUES (?, ?, ?, ?)
            """;

        try (Connection con = DatabaseConnection.getConnection()) {
            int categoryId = getCategoryId(con, expense.getCategory());

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setBigDecimal(1, expense.getAmount());
                ps.setInt(2, categoryId);
                ps.setString(3, expense.getDescription());
                ps.setDate(4, Date.valueOf(expense.getDate()));
                ps.executeUpdate();
            }
        }
    }

    public void updateExpense(Expense expense) throws SQLException {
        String sql = """
            UPDATE expenses
            SET amount = ?, category_id = ?, description = ?, expense_date = ?
            WHERE expense_id = ?
            """;

        try (Connection con = DatabaseConnection.getConnection()) {
            int categoryId = getCategoryId(con, expense.getCategory());

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setBigDecimal(1, expense.getAmount());
                ps.setInt(2, categoryId);
                ps.setString(3, expense.getDescription());
                ps.setDate(4, Date.valueOf(expense.getDate()));
                ps.setInt(5, expense.getId());
                ps.executeUpdate();
            }
        }
    }

    public void deleteExpense(int id) throws SQLException {
        String sql = "DELETE FROM expenses WHERE expense_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public java.math.BigDecimal getTotalExpense() throws SQLException {
        String sql = "SELECT COALESCE(SUM(amount), 0) FROM expenses";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            rs.next();
            return rs.getBigDecimal(1);
        }
    }
}