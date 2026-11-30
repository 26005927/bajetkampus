package bajetkampus;

/**
 * InvalidInputException - custom exception, thrown when typed text cannot be used: letters instead of a number, empty or comma-filled description, unknown category, bad ID (thrown by AppController).
 * Owner: P2 (already complete - P2 explains it in the video).
 *
 * "extends Exception" makes it a CHECKED exception: Java forces every caller
 * to either catch it or declare "throws InvalidInputException".
 */
public class InvalidInputException extends Exception {

    /** @param message a friendly sentence that the menu or GUI shows to the user */
    public InvalidInputException(String message) {
        super(message);
    }
}
