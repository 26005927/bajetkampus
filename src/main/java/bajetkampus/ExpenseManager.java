package bajetkampus;

import java.util.Locale;

/**
 * ExpenseManager - the "brain" of BajetKampus.
 * Owner: P1 (Core Math & Data)
 *
 * It keeps every expense of the current week in a PLAIN ARRAY plus a counter
 * (the brief forbids ArrayList). It also does ALL the maths: category totals,
 * total spent, remaining balance and the food-waste total.
 * Front ends (ConsoleMenu, BajetKampusGUI) never calculate anything themselves.
 */
public class ExpenseManager {

    /** Small on purpose, so the demo (6 expenses) shows the array growing. */
    public static final int START_CAPACITY = 5;

    private Expense[] expenses = new Expense[START_CAPACITY];
    private int count = 0;            // how many slots of the array are really used
    private double budget = 0;        // weekly budget in RM; 0 means "not set yet"
    private String weekStart = "";    // Monday of the week, "yyyy-MM-dd"
    private int nextId = 1;           // id the next new expense will get

    // ---- Helpers for showing money (already written for you) ----

    /**
     * Formats a number with exactly 2 decimals and a dot, e.g. 4.5 becomes "4.50".
     * Locale.US makes sure the dot is used even if a laptop's region uses commas.
     */
    public static String twoDp(double value) {
        return String.format(Locale.US, "%.2f", value);
    }

    /** Formats money for people, e.g. 57.0 becomes "RM57.00" and -5 becomes "-RM5.00". */
    public static String money(double value) {
        if (value < 0) {
            return "-RM" + twoDp(-value);
        }
        return "RM" + twoDp(value);
    }

    // ---- Simple getters and setters (already written for you) ----
    public double getBudget() { return budget; }
    public String getWeekStart() { return weekStart; }
    public void setWeekStart(String weekStart) { this.weekStart = weekStart; }
    public int getCount() { return count; }
    public int getNextId() { return nextId; }

    /**
     * Sets the weekly budget.
     * Business rule: the budget must be more than RM0.
     */
    public void setBudget(double amount) throws InvalidBudgetException {
        // TODO P1.4: throw InvalidBudgetException if amount <= 0, otherwise store it in budget
    }

    /**
     * Adds one expense to the end of the array.
     * Business rule: the amount must be more than RM0.
     * If the array is full it grows first (see growArray).
     */
    public void addExpense(Expense e) throws InvalidAmountException {
        // TODO P1.4: check the amount, grow the array if full, store e at index count, count++, update nextId
    }

    /**
     * Makes a new array twice as big and copies every expense into it.
     * This is what ArrayList does secretly; we do it by hand.
     */
    private void growArray() {
        // TODO P1.4: make a new array twice as long, copy the first count items with a for loop, then replace expenses
    }

    /** Returns the size of the array right now (5, then 10, then 20...). Used by self-tests. */
    public int getCapacity() {
        return expenses.length;
    }

    /**
     * Linear search: looks at each stored expense until the id matches.
     * @return the expense, or null if no expense has that id
     */
    public Expense findById(int id) {
        // TODO P1.5: loop i from 0 to count-1 and return expenses[i] when its id matches
        return null;
    }

    /**
     * Deletes the expense with this id by shifting every later item one place left.
     * @return true if it was deleted, false if the id was not found
     */
    public boolean deleteExpense(int id) {
        // TODO P1.5: find the index, shift later items left, clear the last slot, count--
        return false;
    }

    /**
     * Returns a NEW array holding exactly the stored expenses (no empty slots).
     * Front ends use this to list or show expenses in a table.
     */
    public Expense[] getAllExpenses() {
        // TODO P1.5: make a new array of size count and copy the items in
        return new Expense[0];
    }

    /** Adds up the amounts of one category, e.g. getTotalByCategory("FOOD"). */
    public double getTotalByCategory(String category) {
        // TODO P1.6: loop through the array and add amounts whose getCategory() equals category
        return 0;
    }

    /** Adds up every expense. */
    public double getTotalSpent() {
        // TODO P1.6: loop through the array and add every amount
        return 0;
    }

    /** Budget minus total spent. Negative means over budget. */
    public double getRemaining() {
        // TODO P1.6: return budget minus getTotalSpent()
        return 0;
    }

    /**
     * SDG 12: money spent on food that was thrown away.
     * Only FoodExpense can answer true to isWasted(), so no category check is needed.
     */
    public double getFoodWasteTotal() {
        // TODO P1.6: add the amount of every expense whose isWasted() is true
        return 0;
    }

    /**
     * Builds the weekly summary text shown on screen and saved to summary.txt.
     */
    public String buildSummary() {
        // TODO P1.7: join the lines shown in the guide, using money(...) for every amount
        return "TODO: summary";
    }

    /**
     * Starts a new week: removes every expense but keeps the budget.
     */
    public void clearExpenses() {
        // TODO P1.7: replace expenses with a new array of START_CAPACITY and set count to 0
    }
}
