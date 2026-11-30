package bajetkampus;

/**
 * InvalidAmountException - custom exception, thrown when an amount is zero or negative (thrown by ExpenseManager.addExpense).
 * Owner: P2 (already complete - P2 explains it in the video).
 *
 * "extends Exception" makes it a CHECKED exception: Java forces every caller
 * to either catch it or declare "throws InvalidAmountException".
 */
public class InvalidAmountException extends Exception {

    /** @param message a friendly sentence that the menu or GUI shows to the user */
    public InvalidAmountException(String message) {
        super(message);
    }
}
