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
        super(id, description, amount, date);
        this.wasted = wasted;
    }

    /** OVERRIDE: food items always belong to the FOOD category. */
    @Override
    public String getCategory() {
        return "FOOD";
    }

    /** OVERRIDE: unlike the parent, food can really be wasted. */
    @Override
    public boolean isWasted() {
        return wasted;
    }

    /** OVERRIDE: adds " [WASTED]" when the food was thrown away. */
    @Override
    public String toString() {
        if (wasted) {
            return super.toString() + " [WASTED]";
        }

        return super.toString();
    }
}
