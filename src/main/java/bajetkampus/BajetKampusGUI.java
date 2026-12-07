package bajetkampus;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

/**
 * BajetKampusGUI - the Swing window (the GUI the brief requires).
 * Owner: P4 (Testing, Demo & Pitch)
 *
 * The window only READS input and SHOWS results. Every action calls AppController,
 * exactly like ConsoleMenu does, so the GUI never calculates totals itself.
 * The layout (buildLayout) is already written; P4 fills in the on...() methods.
 */
public class BajetKampusGUI extends JFrame {

    private AppController app;

    // Dashboard (top)
    private JTextField budgetField = new JTextField(6);
    private JLabel budgetLabel = new JLabel();
    private JLabel spentLabel = new JLabel();
    private JLabel remainingLabel = new JLabel();
    private JLabel wasteLabel = new JLabel();

    // Add-expense form (middle)
    private JComboBox<String> categoryBox = new JComboBox<>(Expense.CATEGORIES);
    private JTextField descriptionField = new JTextField(14);
    private JTextField amountField = new JTextField(6);
    private JCheckBox wastedBox = new JCheckBox("Thrown away (wasted)");

    // Expense table
    private DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "Category", "Description", "Amount (RM)", "Wasted", "Date"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;   // the table is for viewing only
        }
    };
    private JTable table = new JTable(tableModel);

    // Output area (bottom) and the AI button
    private JTextArea outputArea = new JTextArea(12, 60);
    private JButton aiButton = new JButton("Get AI tips");

    /** Builds the window, shows the loaded data, and saves when the window closes. */
    public BajetKampusGUI(AppController app) {
        super("BajetKampus - Weekly Budget Tracker");
        this.app = app;
        buildLayout();
        refreshDashboard();
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                onExit();
            }
        });
        pack();
        setLocationRelativeTo(null);
    }

    /** Places every component and connects each button to its on...() method (already written). */
    private void buildLayout() {
        JPanel top = new JPanel(new GridLayout(2, 1));
        JPanel budgetRow = new JPanel();
        budgetRow.add(new JLabel("Weekly budget (RM):"));
        budgetRow.add(budgetField);
        JButton setBudgetButton = new JButton("Set budget");
        budgetRow.add(setBudgetButton);
        JPanel numbersRow = new JPanel(new GridLayout(1, 4, 10, 0));
        Font big = budgetLabel.getFont().deriveFont(Font.BOLD, 14f);
        budgetLabel.setFont(big);
        spentLabel.setFont(big);
        remainingLabel.setFont(big);
        wasteLabel.setFont(big);
        numbersRow.add(budgetLabel);
        numbersRow.add(spentLabel);
        numbersRow.add(remainingLabel);
        numbersRow.add(wasteLabel);
        numbersRow.setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));
        top.add(budgetRow);
        top.add(numbersRow);

        JPanel form = new JPanel();
        form.setBorder(BorderFactory.createTitledBorder("Add expense"));
        form.add(new JLabel("Category:"));
        form.add(categoryBox);
        form.add(new JLabel("Description:"));
        form.add(descriptionField);
        form.add(new JLabel("Amount (RM):"));
        form.add(amountField);
        form.add(wastedBox);
        JButton addButton = new JButton("Add");
        form.add(addButton);

        JPanel center = new JPanel(new BorderLayout());
        center.add(form, BorderLayout.NORTH);
        table.setPreferredScrollableViewportSize(new Dimension(760, 140));
        center.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttons = new JPanel();
        JButton deleteButton = new JButton("Delete selected");
        JButton summaryButton = new JButton("Show summary");
        JButton reportButton = new JButton("Save summary report");
        JButton newWeekButton = new JButton("Start new week");
        JButton saveButton = new JButton("Save");
        buttons.add(deleteButton);
        buttons.add(summaryButton);
        buttons.add(reportButton);
        buttons.add(aiButton);
        buttons.add(newWeekButton);
        buttons.add(saveButton);

        outputArea.setEditable(false);
        outputArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(buttons, BorderLayout.NORTH);
        bottom.add(new JScrollPane(outputArea), BorderLayout.CENTER);

        setLayout(new BorderLayout());
        add(top, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        // Connect buttons to methods. "e -> onAdd()" means: when clicked, run onAdd().
        setBudgetButton.addActionListener(e -> onSetBudget());
        addButton.addActionListener(e -> onAddExpense());
        deleteButton.addActionListener(e -> onDeleteSelected());
        summaryButton.addActionListener(e -> onShowSummary());
        reportButton.addActionListener(e -> onSaveReport());
        aiButton.addActionListener(e -> onAiTips());
        newWeekButton.addActionListener(e -> onStartNewWeek());
        saveButton.addActionListener(e -> outputArea.setText(app.saveData()));
        // Only food can be wasted, so the tick box works only when FOOD is chosen.
        categoryBox.addActionListener(e -> {
            boolean food = "FOOD".equals(categoryBox.getSelectedItem());
            wastedBox.setEnabled(food);
            if (!food) {
                wastedBox.setSelected(false);
            }
        });
    }

    /** Re-reads every number and every expense from the backend and shows them. */
    private void refreshDashboard() {
        ExpenseManager m = app.getManager();
        budgetLabel.setText("Budget: " + ExpenseManager.money(m.getBudget()));
        spentLabel.setText("Spent: " + ExpenseManager.money(m.getTotalSpent()));
        remainingLabel.setText("Remaining: " + ExpenseManager.money(m.getRemaining()));
        wasteLabel.setText("Food wasted: " + ExpenseManager.money(m.getFoodWasteTotal()));

        tableModel.setRowCount(0);   // remove old rows
        Expense[] all = m.getAllExpenses();
        for (int i = 0; i < all.length; i++) {
            Expense e = all[i];
            tableModel.addRow(new Object[]{e.getId(), e.getCategory(), e.getDescription(),
                    ExpenseManager.twoDp(e.getAmount()), e.isWasted() ? "Yes" : "", e.getDate()});
        }
    }

    /** "Set budget" button. */
    private void onSetBudget() {
        try {
            app.setBudget(budgetField.getText());
            outputArea.setText("Budget set to " + ExpenseManager.money(app.getManager().getBudget())
                    + " for the week starting " + app.getManager().getWeekStart() + ".");
            refreshDashboard();
        } catch (InvalidInputException ex) {
            showError("Input error", ex.getMessage());
        } catch (InvalidBudgetException ex) {
            showError("Budget error", ex.getMessage());
        }
    }

    /** "Add" button. */
    private void onAddExpense() {
        try {
            Expense e = app.addExpense((String) categoryBox.getSelectedItem(),
                    descriptionField.getText(), amountField.getText(), wastedBox.isSelected());
            outputArea.setText("Added: " + e);
            descriptionField.setText("");
            amountField.setText("");
            wastedBox.setSelected(false);
            refreshDashboard();
        } catch (InvalidInputException ex) {
            showError("Input error", ex.getMessage());
        } catch (InvalidAmountException ex) {
            showError("Amount error", ex.getMessage());
        }
    }

    /** "Delete selected" button: deletes the row picked in the table. */
    private void onDeleteSelected() {
        int row = table.getSelectedRow();
        if (row == -1) {
            showError("Nothing selected", "Click an expense in the table first.");
            return;
        }
        String id = tableModel.getValueAt(row, 0).toString();
        try {
            app.deleteExpense(id);
            outputArea.setText("Deleted expense #" + id + ".");
            refreshDashboard();
        } catch (InvalidInputException ex) {
            showError("Input error", ex.getMessage());
        }
    }

    /** "Show summary" button. */
    private void onShowSummary() {
        outputArea.setText(app.getSummary());
    }

    /** "Save summary report" button. */
    private void onSaveReport() {
        outputArea.setText(app.saveSummaryReport());
    }

    /**
     * "Get AI tips" button. The AI can take a few seconds, so it runs on a separate
     * thread; otherwise the whole window would freeze while waiting.
     */
    private void onAiTips() {
        aiButton.setEnabled(false);
        outputArea.setText("Asking the AI... (this can take a few seconds)");
        new Thread(() -> {
            String tips = app.getSpendingTips();          // slow part, off the window thread
            SwingUtilities.invokeLater(() -> {           // back on the window thread
                outputArea.setText(tips);
                aiButton.setEnabled(true);
            });
        }).start();
    }

    /** "Start new week" button: archives summary, clears expenses, keeps budget. */
    private void onStartNewWeek() {
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Save this week's summary to summary.txt and clear all expenses for a new week?",
                "Start new week",
                JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            outputArea.setText(app.startNewWeek());
            refreshDashboard();
        }
    }

    /** Closing the window saves first, then exits. */
    private void onExit() {
        System.out.println(app.saveData());
        dispose();
        System.exit(0);
    }

    /** Shows a friendly warning box (already written). */
    private void showError(String title, String message) {
        JOptionPane.showMessageDialog(this, message, title, JOptionPane.WARNING_MESSAGE);
    }
}
