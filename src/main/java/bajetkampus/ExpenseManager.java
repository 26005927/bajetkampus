
package bajetkampus;

import java.util.Locale;

/**
 * ExpenseManager - the brain of BajetKampus.
 * Owner: P1 (Core Math & Data)
 *
 * Stores all expenses in a plain array and handles the calculations
 * for total spending, category totals, remaining budget and food waste.
 */
public class ExpenseManager {

    // ===== 1. ARRAY AND VARIABLES =====

    /** Initial array capacity. The array grows when it becomes full. */
    public static final int START_CAPACITY = 5;

    private Expense[] expenses = new Expense[START_CAPACITY];
    private int count = 0;          // Number of expenses currently stored
    private double budget = 0;      // Weekly budget in RM
    private String weekStart = "";  // Monday of the week
    private int nextId = 1;         // ID for the next new expense


    // ===== 2. MONEY FORMATTING =====

    /** Formats a number to exactly 2 decimal places. */
    public static String twoDp(double value) {
        return String.format(Locale.US, "%.2f", value);
    }

    /** Formats a number as Malaysian Ringgit. */
    public static String money(double value) {
        if (value < 0) {
            return "-RM" + twoDp(-value);
        }

        return "RM" + twoDp(value);
    }


    // ===== 3. GETTERS AND SETTERS =====

    public double getBudget() {
        return budget;
    }

    public String getWeekStart() {
        return weekStart;
    }

    public void setWeekStart(String weekStart) {
        this.weekStart = weekStart;
    }

    public int getCount() {
        return count;
    }

    public int getNextId() {
        return nextId;
    }

    /** Returns the current array capacity. */
    public int getCapacity() {
        return expenses.length;
    }


    // ===== 4. BUDGET AND ADDING EXPENSES =====

    /** Sets the weekly budget. The amount must be more than RM0. */
    public void setBudget(double amount) throws InvalidBudgetException {
        if (amount <= 0) {
            throw new InvalidBudgetException("Budget must be more than RM0.");
        }

        budget = amount;
    }

    /** Adds an expense to the array. */
    public void addExpense(Expense e) throws InvalidAmountException {

        // Check whether the expense is valid
        if (e == null || e.getAmount() <= 0) {
            throw new InvalidAmountException("Expense amount must be more than RM0.");
        }

        // Make the array bigger if it is full
        if (count == expenses.length) {
            growArray();
        }

        // Store the expense and update the counters
        expenses[count] = e;
        count++;

        // Keep the next ID higher than the ID just added
        nextId = Math.max(nextId, e.getId() + 1);
    }

    /** Doubles the array capacity and copies the existing expenses. */
    private void growArray() {
        Expense[] newExpenses = new Expense[expenses.length * 2];

        for (int i = 0; i < count; i++) {
            newExpenses[i] = expenses[i];
        }

        expenses = newExpenses;
    }


    // ===== 5. FINDING AND DELETING EXPENSES =====

    /** Finds an expense using its ID. Returns null if it is not found. */
    public Expense findById(int id) {
        for (int i = 0; i < count; i++) {
            if (expenses[i].getId() == id) {
                return expenses[i];
            }
        }

        return null;
    }

    /** Deletes an expense and shifts the remaining expenses to the left. */
    public boolean deleteExpense(int id) {
        int index = -1;

        // Find the position of the expense
        for (int i = 0; i < count; i++) {
            if (expenses[i].getId() == id) {
                index = i;
                break;
            }
        }

        // Stop if the ID does not exist
        if (index == -1) {
            return false;
        }

        // Shift the expenses after it one position to the left
        for (int i = index; i < count - 1; i++) {
            expenses[i] = expenses[i + 1];
        }

        // Clear the last occupied position
        expenses[count - 1] = null;
        count--;

        return true;
    }


    // ===== 6. GETTING ALL EXPENSES =====

    /** Returns a new array containing only the stored expenses. */
    public Expense[] getAllExpenses() {
        Expense[] allExpenses = new Expense[count];

        for (int i = 0; i < count; i++) {
            allExpenses[i] = expenses[i];
        }

        return allExpenses;
    }


    // ===== 7. SPENDING CALCULATIONS =====

    /** Calculates the total spent in one category. */
    public double getTotalByCategory(String category) {
        double total = 0;

        for (int i = 0; i < count; i++) {
            if (expenses[i].getCategory().equalsIgnoreCase(category)) {
                total += expenses[i].getAmount();
            }
        }

        return total;
    }

    /** Calculates the total spent across all categories. */
    public double getTotalSpent() {
        double total = 0;

        for (int i = 0; i < count; i++) {
            total += expenses[i].getAmount();
        }

        return total;
    }

    /** Calculates the remaining budget. */
    public double getRemaining() {
        return budget - getTotalSpent();
    }

    /** Calculates the total amount spent on wasted food. */
    // SDG 12: money spent on food that was thrown away.
    // Only FoodExpense can answer true to isWasted(), so no category check is needed.
    public double getFoodWasteTotal() {
        double total = 0;

        for (int i = 0; i < count; i++) {
            if (expenses[i].isWasted()) {
                total += expenses[i].getAmount();
            }
        }

        return total;
    }


    // ===== 8. WEEKLY SUMMARY AND RESET =====

    /** Builds the weekly summary displayed on screen and saved to summary.txt. */
    public String buildSummary() {
        String summary = "WEEKLY SUMMARY\n\n";

        summary += "Week Starting: " + weekStart + "\n";
        summary += "Weekly Budget: " + money(budget) + "\n\n";

        summary += "Total Expenses: " + count + "\n";
        summary += "Food: " + money(getTotalByCategory("FOOD")) + "\n";
        summary += "Transport: " + money(getTotalByCategory("TRANSPORT")) + "\n";
        summary += "Other: " + money(getTotalByCategory("OTHER")) + "\n\n";

        summary += "Total Spent: " + money(getTotalSpent()) + "\n";
        summary += "Remaining     : " + money(getRemaining()) + "\n";
        summary += "Food wasted   : " + money(getFoodWasteTotal()) + "\n";
        
        return summary;
    }

    /** Removes all expenses and starts with the initial array capacity again. */
    public void clearExpenses() {
        expenses = new Expense[START_CAPACITY];
        count = 0;
    }
}
