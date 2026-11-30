package bajetkampus;

import java.util.Scanner;

/**
 * ConsoleMenu - the Scanner text menu the brief requires.
 * Owner: P2 (Menu & File Saving)
 *
 * It only reads text, calls AppController, and prints results or error messages.
 * It never does maths itself. Every custom exception is caught here, so a wrong
 * entry prints a message and the menu simply shows again.
 */
public class ConsoleMenu {

    private AppController app;
    private Scanner in;

    /** @param in the one Scanner on System.in, shared with Main (never make two) */
    public ConsoleMenu(AppController app, Scanner in) {
        this.app = app;
        this.in = in;
    }

    /** Shows the menu again and again until the user chooses 0. */
    public void run() {
        // TODO P2.8: loop: printMenu(), read a line, switch on it, call the do...() method
        System.out.println("TODO: menu");
    }

    /** Prints the menu options and the current remaining balance. */
    private void printMenu() {
        // TODO P2.8: print the title, the remaining balance and the 9 options
    }

    /** Menu option 1. */
    private void doSetBudget() {
        // TODO P2.9: ask for the amount, call app.setBudget inside try, catch each custom exception separately
    }

    /** Menu option 2. Asks "wasted?" only for food. */
    private void doAddExpense() {
        // TODO P2.9: ask category, description, amount (and wasted y/n only for food), call app.addExpense, catch both exceptions
    }

    /** Menu option 3. */
    private void doDeleteExpense() {
        // TODO P2.10: list the expenses, ask for an ID, call app.deleteExpense, say deleted or not found
    }

    /** Menu option 4. */
    private void doListExpenses() {
        // TODO P2.10: get app.getManager().getAllExpenses() and print each one (or "No expenses yet.")
    }
}
