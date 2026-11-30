package bajetkampus;

/**
 * AIServiceException - thrown by AIHelper.ask() when the AI cannot answer:
 * no config.txt, no API key, no internet, server error or an unreadable reply.
 * Owner: P3 (already complete).
 *
 * SpendingAdvisor catches it and shows offline tips, so the app never stops working.
 */
public class AIServiceException extends Exception {

    /** @param message why the AI is unavailable, in plain words */
    public AIServiceException(String message) {
        super(message);
    }
}
