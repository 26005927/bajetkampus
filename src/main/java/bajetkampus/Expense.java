package bajetkampus;

/**
 * Expense
 * Parent class for all spending records in BajetKampus.
 *
 * This is an abstract class, meaning we cannot create a plain Expense object.
 * Instead, we create one of its child classes:
 * FoodExpense, TransportExpense or OtherExpense.
 *
 * All expense types share the same basic information:
 * ID, description, amount and date.
 */
public abstract class Expense {

    // ==========================================
    // 1. EXPENSE CATEGORIES
    // ==========================================

    /**
     * Stores the three available expense categories.
     */
    public static final String[] CATEGORIES = {
        "FOOD", "TRANSPORT", "OTHER"
    };


    // ==========================================
    // 2. INSTANCE VARIABLES
    // ==========================================

    protected int id;
    protected String description;
    protected double amount;
    protected String date;


    // ==========================================
    // 3. CONSTRUCTOR
    // ==========================================

    /**
     * Initialises the four shared expense details.
     * Child classes call this constructor using super().
     */
    public Expense(int id, String description, double amount, String date) {

        this.id = id;
        this.description = description;
        this.amount = amount;
        this.date = date;
    }


    // ==========================================
    // 4. GETTER METHODS
    // ==========================================

    /**
     * Returns the expense ID.
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the expense description.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Returns the expense amount.
     */
    public double getAmount() {
        return amount;
    }

    /**
     * Returns the expense date.
     */
    public String getDate() {
        return date;
    }


    // ==========================================
    // 5. ABSTRACT METHOD
    // ==========================================

    /**
     * Each child class must return its own category:
     * FOOD, TRANSPORT or OTHER.
     */
    public abstract String getCategory();


    // ==========================================
    // 6. FOOD WASTE CHECK
    // ==========================================

    /**
     * Checks whether the expense was wasted.
     * By default, an expense is not wasted.
     * FoodExpense overrides this method.
     */
    public boolean isWasted() {
        return false;
    }


    // ==========================================
    // 7. DISPLAY EXPENSE INFORMATION
    // ==========================================

    /**
     * Returns the expense details as a readable String.
     *
     * Example:
     * #1 FOOD - Nasi lemak - RM4.50 (2026-12-07)
     */
    @Override
    public String toString() {

        return "#" + id + " " + getCategory() + " - "
                + description + " - "
                + ExpenseManager.money(amount)
                + " (" + date + ")";
    }


    // ==========================================
    // 8. FACTORY METHOD
    // ==========================================

    /**
     * Creates the correct expense object based on its category.
     *
     * Returns:
     * FoodExpense, TransportExpense or OtherExpense.
     * Returns null if the category is unknown.
     */
    public static Expense create(int id, String category,
                                 String description, double amount,
                                 boolean wasted, String date) {

        if (category == null) {
            return null;
        }

        if (category.equalsIgnoreCase("FOOD")) {

            return new FoodExpense(id, description, amount, wasted, date);

        } else if (category.equalsIgnoreCase("TRANSPORT")) {

            return new TransportExpense(id, description, amount, date);

        } else if (category.equalsIgnoreCase("OTHER")) {

            return new OtherExpense(id, description, amount, date);
        }

        return null;
    }
}