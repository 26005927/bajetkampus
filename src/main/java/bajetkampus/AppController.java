package bajetkampus;

import java.time.DayOfWeek;
import java.time.LocalDate;

/**
 * AppController - the bridge between the FRONT ENDS and the Java BACKEND.
 * Owner: P2 (Menu & File Saving)
 *
 * ConsoleMenu and BajetKampusGUI both call only this class. It turns typed TEXT
 * into checked values (input validation), then passes them to ExpenseManager,
 * DataStore and SpendingAdvisor. Because both front ends share it, the rules
 * are written once and work the same in the text menu and in the window.
 */
public class AppController {

    private ExpenseManager manager = new ExpenseManager();
    private SpendingAdvisor advisor = new SpendingAdvisor();

    /** Gives front ends read access to the numbers (getBudget, getRemaining...). */
    public ExpenseManager getManager() {
        return manager;
    }

    /** Today's date as "yyyy-MM-dd". */
    public static String today() {
        return LocalDate.now().toString();
    }

    /** The Monday of the current week as "yyyy-MM-dd". */
    public static String mondayOfThisWeek() {
        return LocalDate.now().with(DayOfWeek.MONDAY).toString();
    }

    // ------------------------------------------------------------------
    // Input validation: text in, safe value out (or InvalidInputException)
    // ------------------------------------------------------------------

    /**
     * Converts typed text such as "4.50" into a number.
     * Letters, blanks, "NaN" and "Infinity" are rejected instead of crashing.
     */
    public static double parseAmount(String text) throws InvalidInputException {
        if (text == null || text.trim().isEmpty()) {
            throw new InvalidInputException("Please type an amount, for example 4.50.");
        }
        double value;
        try {
            value = Double.parseDouble(text.trim());
        } catch (NumberFormatException ex) {
            throw new InvalidInputException("\"" + text.trim()
                    + "\" is not a number. Type digits only, for example 4.50 (no RM).");
        }
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            throw new InvalidInputException("Please type a normal amount, for example 4.50.");
        }
        return value;
    }

    /**
     * Checks a description: not empty, no commas (they would break expenses.txt), max 40 characters.
     */
    public static String cleanDescription(String text) throws InvalidInputException {
        if (text == null || text.trim().isEmpty()) {
            throw new InvalidInputException("Description cannot be empty.");
        }
        String clean = text.trim();
        if (clean.contains(",")) {
            throw new InvalidInputException("Description cannot contain commas (they break the save file).");
        }
        if (clean.length() > 40) {
            throw new InvalidInputException("Description must be 40 characters or less.");
        }
        return clean;
    }

    /**
     * Accepts "FOOD", "food", "1" (and the same for TRANSPORT = 2, OTHER = 3).
     * @return the category in capitals, e.g. "FOOD"
     */
    public static String parseCategory(String text) throws InvalidInputException {
        if (text == null) {
            throw new InvalidInputException("Please choose a category.");
        }
        String t = text.trim().toUpperCase();
        if (t.equals("1")) {
            t = "FOOD";
        } else if (t.equals("2")) {
            t = "TRANSPORT";
        } else if (t.equals("3")) {
            t = "OTHER";
        }
        for (int i = 0; i < Expense.CATEGORIES.length; i++) {
            if (Expense.CATEGORIES[i].equals(t)) {
                return t;
            }
        }
        throw new InvalidInputException("Unknown category \"" + text.trim()
                + "\". Choose 1 (FOOD), 2 (TRANSPORT) or 3 (OTHER).");
    }

    // ------------------------------------------------------------------
    // Actions the front ends call
    // ------------------------------------------------------------------

    /**
     * Sets the weekly budget from typed text and starts the week on this Monday.
     */
    public void setBudget(String amountText) throws InvalidInputException, InvalidBudgetException {
        double amount = parseAmount(amountText);
        manager.setBudget(amount);           // may throw InvalidBudgetException
        manager.setWeekStart(mondayOfThisWeek());
    }

    /**
     * Checks all typed fields, builds the right Expense child and stores it.
     * Only FOOD can be wasted; the flag is ignored for other categories.
     * @return the new expense (front ends show it to the user)
     */
    public Expense addExpense(String categoryText, String descriptionText, String amountText,
                              boolean wasted) throws InvalidInputException, InvalidAmountException {
        String category = parseCategory(categoryText);
        String description = cleanDescription(descriptionText);
        double amount = parseAmount(amountText);
        boolean reallyWasted = wasted && category.equals("FOOD");
        Expense e = Expense.create(manager.getNextId(), category, description, amount,
                reallyWasted, today());
        manager.addExpense(e);               // may throw InvalidAmountException
        return e;
    }

    /**
     * Deletes by typed ID text, e.g. "6".
     * @return true if deleted, false if no expense has that ID
     */
    public boolean deleteExpense(String idText) throws InvalidInputException {
        if (idText == null || idText.trim().isEmpty()) {
            throw new InvalidInputException("Please enter an ID number.");
        }
        int id;
        try {
            id = Integer.parseInt(idText.trim());
        } catch (NumberFormatException ex) {
            throw new InvalidInputException("\"" + idText.trim() + "\" is not an ID number.");
        }
        return manager.deleteExpense(id);
    }

    /** The weekly summary text (calculated by ExpenseManager). */
    public String getSummary() {
        return manager.buildSummary();
    }

    /** Two spending tips from the AI, or offline tips if the AI is unavailable (P3's code). */
    public String getSpendingTips() {
        return advisor.getTips(manager);
    }

    /** Loads saved files into the manager. Call once when the program starts. */
    public String loadData() {
        return DataStore.loadAll(manager);
    }

    /**
     * Saves budget.txt and expenses.txt.
     * @return a message for the user
     */
    public String saveData() {
        if (DataStore.saveAll(manager)) {
            return "Saved to budget.txt and expenses.txt.";
        }
        return "Could not save. Check that the project folder is not read-only.";
    }

    /**
     * Adds this week's summary to summary.txt (the "generated report" the brief asks for).
     */
    public String saveSummaryReport() {
        if (DataStore.appendSummary(getSummary())) {
            return "Summary added to summary.txt.";
        }
        return "Could not write summary.txt.";
    }

    /**
     * Ends the week: saves the summary report, clears the expenses, keeps the budget.
     */
    public String startNewWeek() {
        saveSummaryReport();
        manager.clearExpenses();
        manager.setWeekStart(mondayOfThisWeek());
        saveData();
        return "Last week's summary was added to summary.txt. Expenses cleared; budget kept at "
                + ExpenseManager.money(manager.getBudget()) + ".";
    }
}
