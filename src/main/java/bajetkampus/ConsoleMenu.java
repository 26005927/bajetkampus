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
        boolean running = true;
        while (running) {
            printMenu();
            if (!in.hasNextLine()) {
                break;   // input closed
            }
            String choice = in.nextLine().trim();
            switch (choice) {
                case "1": doSetBudget(); break;
                case "2": doAddExpense(); break;
                case "3": doDeleteExpense(); break;
                case "4": doListExpenses(); break;
                case "5": System.out.println(app.getSummary()); break;
                case "6": System.out.println(app.getSpendingTips()); break;
                case "7": System.out.println(app.saveSummaryReport()); break;
                case "8": System.out.println(app.startNewWeek()); break;
                case "0":
                    System.out.println(app.saveData());
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Type a number from 0 to 8.");
            }
        }
    }

    /** Prints the menu options and the current remaining balance. */
    private void printMenu() {
        ExpenseManager m = app.getManager();
        System.out.println();
        System.out.println("===== BajetKampus - Student Menu =====");
        System.out.println("Budget " + ExpenseManager.money(m.getBudget())
                + " | Remaining " + ExpenseManager.money(m.getRemaining()));
        System.out.println("1. Set weekly budget");
        System.out.println("2. Add expense");
        System.out.println("3. Delete expense");
        System.out.println("4. List all expenses");
        System.out.println("5. View weekly summary");
        System.out.println("6. Get AI spending tips");
        System.out.println("7. Save summary report to summary.txt");
        System.out.println("8. Start a new week");
        System.out.println("0. Save and exit");
        System.out.print("Choose: ");
    }

    /** Menu option 1. */
    private void doSetBudget() {
        System.out.print("Weekly budget in RM (e.g. 100): ");
        String text = in.nextLine();
        try {
            app.setBudget(text);
            System.out.println("Budget set to " + ExpenseManager.money(app.getManager().getBudget())
                    + " for the week starting " + app.getManager().getWeekStart() + ".");
        } catch (InvalidInputException ex) {
            System.out.println("Input error: " + ex.getMessage());
        } catch (InvalidBudgetException ex) {
            System.out.println("Budget error: " + ex.getMessage());
        }
    }

    /** Menu option 2. Asks "wasted?" only for food. */
    private void doAddExpense() {
        System.out.print("Category - 1 FOOD, 2 TRANSPORT, 3 OTHER: ");
        String category = in.nextLine();
        System.out.print("Description (no commas): ");
        String description = in.nextLine();
        System.out.print("Amount in RM (e.g. 4.50): ");
        String amount = in.nextLine();
        boolean wasted = false;
        String c = category.trim();
        if (c.equals("1") || c.equalsIgnoreCase("FOOD")) {
            System.out.print("Did you throw this food away? (y/n): ");
            wasted = in.nextLine().trim().equalsIgnoreCase("y");
        }
        try {
            Expense e = app.addExpense(category, description, amount, wasted);
            System.out.println("Added: " + e);
        } catch (InvalidInputException ex) {
            System.out.println("Input error: " + ex.getMessage());
        } catch (InvalidAmountException ex) {
            System.out.println("Amount error: " + ex.getMessage());
        }
    }

    /** Menu option 3. */
    private void doDeleteExpense() {
        doListExpenses();
        System.out.print("ID to delete: ");
        String text = in.nextLine();
        try {
            if (app.deleteExpense(text)) {
                System.out.println("Deleted expense #" + text.trim() + ".");
            } else {
                System.out.println("No expense has ID " + text.trim() + ".");
            }
        } catch (InvalidInputException ex) {
            System.out.println("Input error: " + ex.getMessage());
        }
    }

    /** Menu option 4. */
    private void doListExpenses() {
        Expense[] all = app.getManager().getAllExpenses();
        if (all.length == 0) {
            System.out.println("No expenses yet.");
            return;
        }
        for (int i = 0; i < all.length; i++) {
            System.out.println(all[i]);
        }
    }
}
