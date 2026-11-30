package bajetkampus;

/**
 * Expense - the PARENT class for every spending record.
 * Owner: P1 (Core Math & Data)
 *
 * This class is ABSTRACT, so nobody can create a plain "Expense".
 * You always create a child: FoodExpense, TransportExpense or OtherExpense.
 * Each child overrides getCategory(). FoodExpense also overrides isWasted()
 * and toString(). This is the project's inheritance hierarchy.
 */
public abstract class Expense {

    /** The three categories, in the order menus and summaries show them. */
    public static final String[] CATEGORIES = {"FOOD", "TRANSPORT", "OTHER"};

    protected int id;              // unique number in this week, starts at 1
    protected String description;  // e.g. "Nasi lemak" (no commas allowed)
    protected double amount;       // in RM, always more than 0
    protected String date;         // "yyyy-MM-dd", e.g. "2026-12-07"

    /**
     * Stores the four shared fields. Child classes call this with super(...).
     */
    public Expense(int id, String description, double amount, String date) {
        // TODO P1.1: store the four parameters in the four fields (use this.id = id; ...)
    }

    // ---- Getters (already written for you) ----
    public int getId() { return id; }
    public String getDescription() { return description; }
    public double getAmount() { return amount; }
    public String getDate() { return date; }

    /**
     * Each child class returns its own category word: "FOOD", "TRANSPORT" or "OTHER".
     * Abstract = no body here; every child MUST override it.
     */
    public abstract String getCategory();

    /**
     * Was this item thrown away? Only food can be wasted, so the parent always
     * answers false. FoodExpense overrides this method.
     */
    public boolean isWasted() {
        return false;
    }

    /**
     * One line of text for lists, e.g. "#1 FOOD - Nasi lemak - RM4.50 (2026-12-07)".
     */
    @Override
    public String toString() {
        // TODO P1.1: build the text using getCategory() and ExpenseManager.money(amount)
        return "TODO";
    }

    /**
     * FACTORY method: builds the right child object from a category word.
     * Everyone (P2's DataStore and AppController) creates expenses through here.
     *
     * @return a FoodExpense, TransportExpense or OtherExpense, or null if the category is unknown
     */
    public static Expense create(int id, String category, String description,
                                 double amount, boolean wasted, String date) {
        // TODO P1.3: use if / else if on category to return the right child object
        return null;
    }
}
