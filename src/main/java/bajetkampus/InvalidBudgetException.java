package bajetkampus;

/**
 * InvalidBudgetException - custom exception, thrown when the weekly budget is zero or negative (thrown by ExpenseManager.setBudget).
 * Owner: P2 (already complete - P2 explains it in the video).
 *
 * "extends Exception" makes it a CHECKED exception: Java forces every caller
 * to either catch it or declare "throws InvalidBudgetException".
 */
public class InvalidBudgetException extends Exception {

    /** @param message a friendly sentence that the menu or GUI shows to the user */
    public InvalidBudgetException(String message) {
        super(message);
    }
}
