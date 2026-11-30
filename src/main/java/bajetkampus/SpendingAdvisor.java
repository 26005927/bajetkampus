package bajetkampus;

/**
 * SpendingAdvisor - turns the week's numbers into two spending tips.
 * Owner: P3 (AI Feature)
 *
 * Java calculates every number first (ExpenseManager). The AI only gets the
 * finished totals and writes advice. If the AI is unavailable, AIServiceException
 * is CAUGHT here and offline tips are shown instead, so the app keeps working.
 */
public class SpendingAdvisor {

    /**
     * Builds the plain-English question sent to the AI, using numbers from ExpenseManager.
     */
    public String buildPrompt(ExpenseManager m) {
        // TODO P3.5: join the sentences shown in the guide, using ExpenseManager.money(...) for each number
        return "";
    }

    /**
     * Two rule-based tips that need no internet: one about the biggest category,
     * one about food waste (SDG 12).
     */
    public String getOfflineTips(ExpenseManager m) {
        // TODO P3.6: find the biggest category with a loop, pick tip 1 with if/else, then build tip 2 from the food-waste total
        return "";
    }

    /**
     * The one method the front ends use. Tries the AI; if AIServiceException is thrown,
     * catches it and returns a clear fallback message plus the offline tips.
     */
    public String getTips(ExpenseManager m) {
        // TODO P3.7: return a message if there are no expenses; else try AIHelper.ask(buildPrompt(m)) and catch AIServiceException
        return "TODO: tips";
    }
}
