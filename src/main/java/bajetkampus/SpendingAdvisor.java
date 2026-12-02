package bajetkampus;

/**
 * Turns the week's calculated totals into a prompt for the AI,
 * and falls back to offline tips if the AI service cannot be reached.
 */
public class SpendingAdvisor {

    /**
     * Builds the prompt using only numbers already calculated by ExpenseManager.
     */
    public String buildPrompt(ExpenseManager m) {
        String p = "I am a university student in Malaysia tracking a weekly budget. ";
        p += "Budget: " + ExpenseManager.money(m.getBudget()) + ". ";
        p += "Spent this week - Food: " + ExpenseManager.money(m.getTotalByCategory("FOOD"))
                + ", Transport: " + ExpenseManager.money(m.getTotalByCategory("TRANSPORT"))
                + ", Other: " + ExpenseManager.money(m.getTotalByCategory("OTHER")) + ". ";
        p += "Total spent: " + ExpenseManager.money(m.getTotalSpent())
                + ". Remaining: " + ExpenseManager.money(m.getRemaining()) + ". ";
        p += "Food bought but thrown away: " + ExpenseManager.money(m.getFoodWasteTotal()) + ". ";
        p += "Give exactly two short, practical money-saving tips for a student, numbered 1 and 2. "
                + "Use only the numbers given; do not recalculate them.";
        return p;
    }

    /**
     * Generates two rule-based tips when the AI is offline:
     * Tip 1 targets the biggest spending category; Tip 2 targets food waste (SDG 12).
     */
    public String getOfflineTips(ExpenseManager m) {
        // Tip 1: the category with the highest total
        String biggest = Expense.CATEGORIES[0];
        double biggestTotal = m.getTotalByCategory(biggest);
        for (int i = 1; i < Expense.CATEGORIES.length; i++) {
            double t = m.getTotalByCategory(Expense.CATEGORIES[i]);
            if (t > biggestTotal) {
                biggest = Expense.CATEGORIES[i];
                biggestTotal = t;
            }
        }

        String tip1;
        if (biggest.equals("FOOD")) {
            tip1 = "1. Food is your biggest cost (" + ExpenseManager.money(biggestTotal)
                    + "). Cook simple meals or pick cheaper cafeteria options a few days a week.";
        } else if (biggest.equals("TRANSPORT")) {
            tip1 = "1. Transport is your biggest cost (" + ExpenseManager.money(biggestTotal)
                    + "). Use the campus shuttle bus or share rides instead of e-hailing alone.";
        } else {
            tip1 = "1. Other spending is your biggest cost (" + ExpenseManager.money(biggestTotal)
                    + "). Make a short list before you shop and wait a day before buying extras.";
        }

        // Tip 2: food waste (SDG 12)
        double waste = m.getFoodWasteTotal();
        double food = m.getTotalByCategory("FOOD");
        String tip2;
        if (waste > 0 && food > 0) {
            long percent = Math.round(waste / food * 100);
            tip2 = "2. You threw away food worth " + ExpenseManager.money(waste)
                    + " (" + percent + "% of your food spending). Buy smaller portions or share meals to waste less (SDG 12).";
        } else {
            tip2 = "2. No food wasted this week - well done! Keep buying only what you can finish (SDG 12).";
        }

        return tip1 + "\n" + tip2;
    }

    /**
     * Calls the AI for tips, catching AIServiceException so the app falls back cleanly.
     */
    public String getTips(ExpenseManager m) {
        if (m.getCount() == 0) {
            return "Add some expenses first, then ask for tips.";
        }
        try {
            String reply = AIHelper.ask(buildPrompt(m));
            return "AI spending tips:\n" + reply;
        } catch (AIServiceException ex) {
            return "AI is unavailable right now: " + ex.getMessage() + "\n"
                    + "Your budget tracker still works. Offline tips instead:\n"
                    + getOfflineTips(m);
        }
    }
}
