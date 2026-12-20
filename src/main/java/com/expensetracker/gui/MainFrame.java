package com.expensetracker.gui;

import com.expensetracker.model.Expense;
import com.expensetracker.service.ExpenseDAO;
import com.expensetracker.service.CsvExporter;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class MainFrame extends JFrame {

    private final ExpenseDAO dao = new ExpenseDAO();

    private final JTextField amountField = new JTextField(12);
    private final JTextField descriptionField = new JTextField(20);
    private final JTextField dateField =
        new JTextField(LocalDate.now().toString(), 12);
    private final JTextField searchField = new JTextField(18);

    private final JComboBox<String> categoryBox = new JComboBox<>(
        new String[]{"Food", "Transport", "Shopping", "Education",
                     "Entertainment", "Medical", "Others"}
    );

    private final JLabel totalLabel = new JLabel("Total Expense: 0.00");
    private final DefaultTableModel model = new DefaultTableModel(
        new String[]{"ID", "Amount", "Category", "Description", "Date"}, 0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable table = new JTable(model);
    private final TableRowSorter<DefaultTableModel> sorter =
        new TableRowSorter<>(model);

    private int selectedId = -1;

    public MainFrame() {
        setTitle("Personal Expense Tracker");
        setSize(1050, 680);
        setMinimumSize(new Dimension(850, 550));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        buildInterface();
        loadExpenses();
    }

    private void buildInterface() {
        setLayout(new BorderLayout(12, 12));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(31, 41, 55));
        header.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));

        JLabel title = new JLabel("PERSONAL EXPENSE TRACKER");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 23));

        totalLabel.setForeground(Color.WHITE);
        totalLabel.setFont(new Font("SansSerif", Font.BOLD, 17));

        header.add(title, BorderLayout.WEST);
        header.add(totalLabel, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Expense Details"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(7, 8, 7, 8);
        c.fill = GridBagConstraints.HORIZONTAL;

        addField(form, c, 0, 0, "Amount:", amountField);
        addField(form, c, 2, 0, "Category:", categoryBox);
        addField(form, c, 0, 1, "Description:", descriptionField);
        addField(form, c, 2, 1, "Date (YYYY-MM-DD):", dateField);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton saveButton = new JButton("Save Expense");
        JButton clearButton = new JButton("Clear");
        JButton deleteButton = new JButton("Delete Selected");
        JButton exportButton = new JButton("Export CSV");
        JButton refreshButton = new JButton("Refresh");

        buttons.add(saveButton);
        buttons.add(clearButton);
        buttons.add(deleteButton);
        buttons.add(exportButton);
        buttons.add(refreshButton);

        c.gridx = 0;
        c.gridy = 2;
        c.gridwidth = 4;
        form.add(buttons, c);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);

        JPanel top = new JPanel(new BorderLayout());
        top.add(form, BorderLayout.CENTER);
        top.add(searchPanel, BorderLayout.SOUTH);
        add(top, BorderLayout.CENTER);

        table.setRowHeight(27);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.getTableHeader().setFont(
            new Font("SansSerif", Font.BOLD, 13)
        );
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowSorter(sorter);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createTitledBorder("All Expenses"));
        add(scroll, BorderLayout.SOUTH);
        scroll.setPreferredSize(new Dimension(1000, 330));

        saveButton.addActionListener(e -> saveExpense());
        clearButton.addActionListener(e -> clearForm());
        deleteButton.addActionListener(e -> deleteExpense());
        exportButton.addActionListener(e -> exportExpenses());
        refreshButton.addActionListener(e -> loadExpenses());

        searchField.getDocument().addDocumentListener(
            new javax.swing.event.DocumentListener() {
                private void filter() {
                    String text = searchField.getText().trim();
                    if (text.isEmpty()) {
                        sorter.setRowFilter(null);
                    } else {
                        sorter.setRowFilter(
                            RowFilter.regexFilter(
                                "(?i)" + java.util.regex.Pattern.quote(text)
                            )
                        );
                    }
                }

                public void insertUpdate(
                    javax.swing.event.DocumentEvent e) { filter(); }

                public void removeUpdate(
                    javax.swing.event.DocumentEvent e) { filter(); }

                public void changedUpdate(
                    javax.swing.event.DocumentEvent e) { filter(); }
            }
        );

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                int row = table.convertRowIndexToModel(
                    table.getSelectedRow()
                );
                selectedId = Integer.parseInt(
                    model.getValueAt(row, 0).toString()
                );
                amountField.setText(model.getValueAt(row, 1).toString());
                categoryBox.setSelectedItem(model.getValueAt(row, 2));
                descriptionField.setText(
                    model.getValueAt(row, 3).toString()
                );
                dateField.setText(model.getValueAt(row, 4).toString());
                saveButton.setText("Update Expense");
            }
        });
    }

    private void addField(JPanel panel, GridBagConstraints c,
                          int x, int y, String label, JComponent field) {
        c.gridx = x;
        c.gridy = y;
        c.gridwidth = 1;
        panel.add(new JLabel(label), c);
        c.gridx = x + 1;
        panel.add(field, c);
    }

    private void saveExpense() {
        try {
            BigDecimal amount = new BigDecimal(amountField.getText().trim());

            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException(
                    "Amount must be greater than zero."
                );
            }

            String category = (String) categoryBox.getSelectedItem();
            String description = descriptionField.getText().trim();
            LocalDate date = LocalDate.parse(dateField.getText().trim());

            Expense expense = new Expense(
                selectedId, amount, category, description, date
            );

            if (selectedId == -1) {
                dao.addExpense(expense);
                JOptionPane.showMessageDialog(this,
                    "Expense added successfully!");
            } else {
                dao.updateExpense(expense);
                JOptionPane.showMessageDialog(this,
                    "Expense updated successfully!");
            }

            clearForm();
            loadExpenses();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Enter a valid amount.");
        } catch (java.time.format.DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this,
                "Enter date in YYYY-MM-DD format.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Operation failed: " + ex.getMessage());
        }
    }

    private void loadExpenses() {
        try {
            List<Expense> expenses = dao.getAllExpenses();
            model.setRowCount(0);

            for (Expense e : expenses) {
                model.addRow(new Object[]{
                    e.getId(),
                    e.getAmount(),
                    e.getCategory(),
                    e.getDescription(),
                    e.getDate()
                });
            }

            totalLabel.setText(
                "Total Expense: " + dao.getTotalExpense()
            );

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Database error: " + ex.getMessage());
        }
    }

    private void deleteExpense() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this,
                "Select an expense first.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this expense?",
            "Confirm Delete", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                dao.deleteExpense(selectedId);
                clearForm();
                loadExpenses();
                JOptionPane.showMessageDialog(this,
                    "Expense deleted successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                    "Delete failed: " + ex.getMessage());
            }
        }
    }

    private void exportExpenses() {
        try {
            JFileChooser chooser = new JFileChooser();
            chooser.setSelectedFile(
                new java.io.File("expenses.csv")
            );

            if (chooser.showSaveDialog(this) ==
                    JFileChooser.APPROVE_OPTION) {
                new CsvExporter().export(
                    dao.getAllExpenses(),
                    chooser.getSelectedFile().getAbsolutePath()
                );
                JOptionPane.showMessageDialog(this,
                    "CSV exported successfully!");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Export failed: " + ex.getMessage());
        }
    }

    private void clearForm() {
        selectedId = -1;
        amountField.setText("");
        descriptionField.setText("");
        dateField.setText(LocalDate.now().toString());
        categoryBox.setSelectedIndex(0);
        table.clearSelection();

        Component[] components = getComponents();
        // Reset the save button label through the form button panel.
        resetSaveButton();
    }

    private void resetSaveButton() {
        for (Component component : getContentPane().getComponents()) {
            if (component instanceof JPanel) {
                resetButtonInContainer((Container) component);
            }
        }
    }

    private void resetButtonInContainer(Container container) {
        for (Component component : container.getComponents()) {
            if (component instanceof JButton button &&
                    (button.getText().equals("Update Expense") ||
                     button.getText().equals("Save Expense"))) {
                button.setText("Save Expense");
            }
            if (component instanceof Container child) {
                resetButtonInContainer(child);
            }
        }
    }
}