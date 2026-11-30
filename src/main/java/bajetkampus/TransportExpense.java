package bajetkampus;

/**
 * TransportExpense - bus, LRT, Grab, petrol and so on. Cannot be wasted.
 * Owner: P1 (Core Math & Data)
 */
public class TransportExpense extends Expense {

    /** Transport has no extra fields, so it only calls the parent constructor. */
    public TransportExpense(int id, String description, double amount, String date) {
        super(id, description, amount, date);
    }

    /** OVERRIDE: always TRANSPORT. */
    @Override
    public String getCategory() {
        // TODO P1.2: return the word TRANSPORT
        return "";
    }
}
