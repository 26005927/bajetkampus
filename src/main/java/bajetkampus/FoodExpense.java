package bajetkampus;

/**
 * FoodExpense - a food purchase. The only kind of expense that can be "wasted"
 * (bought but thrown away). This is how the app supports SDG 12.
 * Owner: P1 (Core Math & Data)
 */
public class FoodExpense extends Expense {

    private boolean wasted;   // true = the student threw this food away

    /** Calls the parent constructor, then stores the wasted flag. */
    public FoodExpense(int id, String description, double amount, boolean wasted, String date) {
        // TODO P1.2: after super(...), store the wasted flag
        super(id, description, amount, date);
    }

    /** OVERRIDE: food items always belong to the FOOD category. */
    @Override
    public String getCategory() {
        // TODO P1.2: return the word FOOD
        return "";
    }

    /** OVERRIDE: unlike the parent, food can really be wasted. */
    @Override
    public boolean isWasted() {
        // TODO P1.2: return the wasted field
        return false;
    }

    /** OVERRIDE: adds " [WASTED]" to the parent's text when the food was thrown away. */
    @Override
    public String toString() {
        // TODO P1.2: add " [WASTED]" to super.toString() when wasted is true
        return super.toString();
    }
}
