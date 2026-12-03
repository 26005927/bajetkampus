package bajetkampus;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * DataStore - ALL saving and loading of budget.txt, expenses.txt and summary.txt.
 * Owner: P2 (Menu & File Saving)
 *
 * The files sit in the project folder (the folder NetBeans runs the program in).
 * Lines that start with # are comments and are skipped when loading.
 */
public class DataStore {

    // File names. Not final, because SelfTest switches them to test files
    // so it never overwrites your real data.
    public static String EXPENSES_FILE = "expenses.txt";
    public static String BUDGET_FILE = "budget.txt";
    public static String SUMMARY_FILE = "summary.txt";

    /**
     * Turns one expense into one line of text, e.g.
     * "EXP,1,FOOD,Nasi lemak,4.50,false,2026-12-07"
     */
    public static String expenseToLine(Expense e) {
        return "EXP," + e.getId() + "," + e.getCategory() + "," + e.getDescription() + ","
        + ExpenseManager.twoDp(e.getAmount()) + "," + e.isWasted() + "," + e.getDate();
    }

    /**
     * Turns one line of text back into an expense.
     * @return the expense, or null if the line is broken (wrong number of parts, letters in a number...)
     */
    public static Expense lineToExpense(String line) {
        String[] parts = line.split(",");
        if (parts.length != 7 || !parts[0].trim().equals("EXP")) {
            return null;
        }
        try {
            int id = Integer.parseInt(parts[1].trim());
            String category = parts[2].trim();
            String description = parts[3].trim();
            double amount = Double.parseDouble(parts[4].trim());
            boolean wasted = parts[5].trim().equals("true");
            String date = parts[6].trim();
            return Expense.create(id, category, description, amount, wasted, date);
        } catch (NumberFormatException ex) {
            return null;   // letters where a number should be
        }
    }

    /**
     * Saves the budget to budget.txt and every expense to expenses.txt.
     * Both files are fully rewritten each time.
     * @return true if both files were written, false if something went wrong
     */
    public static boolean saveAll(ExpenseManager m) {
        try {
            PrintWriter budgetOut = new PrintWriter(new FileWriter(BUDGET_FILE));
            budgetOut.println("# BajetKampus budget file. Format: BUD,amount,weekStart");
            budgetOut.println("BUD," + ExpenseManager.twoDp(m.getBudget()) + "," + m.getWeekStart());
            budgetOut.close();

            PrintWriter expOut = new PrintWriter(new FileWriter(EXPENSES_FILE));
            expOut.println("# BajetKampus expenses file. Format: EXP,id,CATEGORY,description,amount,wasted,date");
            Expense[] all = m.getAllExpenses();
            for (int i = 0; i < all.length; i++) {
                expOut.println(expenseToLine(all[i]));
            }
            expOut.close();
            return true;
        } catch (IOException ex) {
            System.out.println("Save failed: " + ex.getMessage());
            return false;
        }
    }

    /**
     * Loads budget.txt and expenses.txt into the manager.
     * Broken lines are skipped instead of crashing the program.
     * @return a message for the user, e.g. "Loaded budget RM100.00 and 6 expenses (0 broken lines skipped)."
     */
    public static String loadAll(ExpenseManager m) {
        int loaded = 0;
        int skipped = 0;

        // 1) budget.txt
        try {
            Scanner in = new Scanner(new File(BUDGET_FILE));
            while (in.hasNextLine()) {
                String line = in.nextLine().trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;   // comment or blank line
                }
                String[] parts = line.split(",");
                if (parts.length == 3 && parts[0].equals("BUD")) {
                    try {
                        m.setBudget(Double.parseDouble(parts[1]));
                        m.setWeekStart(parts[2]);
                    } catch (NumberFormatException | InvalidBudgetException ex) {
                        skipped++;   // a budget of 0 is saved before one is set; just skip it
                    }
                }
            }
            in.close();
        } catch (FileNotFoundException ex) {
            return "No saved data yet - starting fresh.";
        }

        // 2) expenses.txt
        try {
            Scanner in = new Scanner(new File(EXPENSES_FILE));
            while (in.hasNextLine()) {
                String line = in.nextLine().trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }
                Expense e = lineToExpense(line);
                if (e == null) {
                    skipped++;
                    continue;
                }
                try {
                    m.addExpense(e);
                    loaded++;
                } catch (InvalidAmountException ex) {
                    skipped++;
                }
            }
            in.close();
        } catch (FileNotFoundException ex) {
            // no expenses saved yet - that is fine
        }

        return "Loaded budget " + ExpenseManager.money(m.getBudget()) + " and " + loaded
                + " expenses (" + skipped + " broken lines skipped).";
    }

    /**
     * Adds a summary block to the END of summary.txt (older weeks stay in the file).
     * @return true if it was written
     */
    public static boolean appendSummary(String summaryText) {
        try {
            PrintWriter out = new PrintWriter(new FileWriter(SUMMARY_FILE, true));   // true = append
            out.println(summaryText);
            out.println();
            out.close();
            return true;
        } catch (IOException ex) {
            System.out.println("Could not write summary: " + ex.getMessage());
            return false;
        }
    }
}
