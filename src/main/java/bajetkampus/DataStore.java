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
        // TODO P2.1: join EXP, id, category, description, amount (2dp), wasted, date with commas
        return "";
    }

    /**
     * Turns one line of text back into an expense.
     * @return the expense, or null if the line is broken (wrong number of parts, letters in a number...)
     */
    public static Expense lineToExpense(String line) {
        // TODO P2.1: split on commas, check there are 7 parts starting with EXP, parse inside try/catch
        return null;
    }

    /**
     * Saves the budget to budget.txt and every expense to expenses.txt.
     * Both files are fully rewritten each time.
     * @return true if both files were written, false if something went wrong
     */
    public static boolean saveAll(ExpenseManager m) {
        // TODO P2.2: write budget.txt (header + BUD line) and expenses.txt (header + one line per expense) with PrintWriter
        return false;
    }

    /**
     * Loads budget.txt and expenses.txt into the manager.
     * Broken lines are skipped instead of crashing the program.
     * @return a message for the user, e.g. "Loaded budget RM100.00 and 6 expenses (0 broken lines skipped)."
     */
    public static String loadAll(ExpenseManager m) {
        // TODO P2.3: read both files with Scanner(new File(...)), skip # lines, rebuild the manager, count broken lines
        return "TODO: load files";
    }

    /**
     * Adds a summary block to the END of summary.txt (older weeks stay in the file).
     * @return true if it was written
     */
    public static boolean appendSummary(String summaryText) {
        // TODO P2.4: open new FileWriter(SUMMARY_FILE, true) so it appends, print the text and a blank line
        return false;
    }
}
