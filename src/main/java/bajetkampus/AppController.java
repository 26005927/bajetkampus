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
        // TODO P2.5: reject blank text, try Double.parseDouble inside try/catch, reject NaN and Infinity
        return 0;
    }

    /**
     * Checks a description: not empty, no commas (they would break expenses.txt), max 40 characters.
     */
    public static String cleanDescription(String text) throws InvalidInputException {
        // TODO P2.5: trim it, then throw InvalidInputException if empty, contains a comma, or is longer than 40
        return text;
    }

    /**
     * Accepts "FOOD", "food", "1" (and the same for TRANSPORT = 2, OTHER = 3).
     * @return the category in capitals, e.g. "FOOD"
     */
    public static String parseCategory(String text) throws InvalidInputException {
        // TODO P2.5: turn 1/2/3 into a category word, upper-case the text, check it is in Expense.CATEGORIES
        return "FOOD";
    }

    // ------------------------------------------------------------------
    // Actions the front ends call
    // ------------------------------------------------------------------

    /**
     * Sets the weekly budget from typed text and starts the week on this Monday.
     */
    public void setBudget(String amountText) throws InvalidInputException, InvalidBudgetException {
        // TODO P2.6: parseAmount, then manager.setBudget, then manager.setWeekStart(mondayOfThisWeek())
    }

    /**
     * Checks all typed fields, builds the right Expense child and stores it.
     * Only FOOD can be wasted; the flag is ignored for other categories.
     * @return the new expense (front ends show it to the user)
     */
    public Expense addExpense(String categoryText, String descriptionText, String amountText,
                              boolean wasted) throws InvalidInputException, InvalidAmountException {
        // TODO P2.6: validate the 3 texts, build with Expense.create(manager.getNextId(), ...), then manager.addExpense
        return null;
    }

    /**
     * Deletes by typed ID text, e.g. "6".
     * @return true if deleted, false if no expense has that ID
     */
    public boolean deleteExpense(String idText) throws InvalidInputException {
        // TODO P2.6: Integer.parseInt inside try/catch (throw InvalidInputException on letters), then manager.deleteExpense
        return false;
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
        // TODO P2.7: call DataStore.saveAll(manager) and return a success or failure sentence
        return "TODO: save";
    }

    /**
     * Adds this week's summary to summary.txt (the "generated report" the brief asks for).
     */
    public String saveSummaryReport() {
        // TODO P2.7: call DataStore.appendSummary(getSummary()) and return a sentence
        return "TODO: report";
    }

    /**
     * Ends the week: saves the summary report, clears the expenses, keeps the budget.
     */
    public String startNewWeek() {
        // TODO P2.7: saveSummaryReport(), manager.clearExpenses(), set the new Monday, saveData()
        return "TODO: new week";
    }
}
