package bajetkampus;

/**
 * OtherExpense - printing, stationery, top-ups and anything that is not food or transport.
 * Owner: P1 (Core Math & Data)
 */
public class OtherExpense extends Expense {

    /** No extra fields, so it only calls the parent constructor. */
    public OtherExpense(int id, String description, double amount, String date) {
        super(id, description, amount, date);
    }

    /** OVERRIDE: always OTHER. */
    @Override
    public String getCategory() {
        // TODO P1.2: return the word OTHER
        return "";
    }
}
