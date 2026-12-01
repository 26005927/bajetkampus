package bajetkampus;

import java.util.Scanner;
import javax.swing.SwingUtilities;

/**
 * Main - starts BajetKampus.
 * Owner: P4 (Testing, Demo & Pitch)
 *
 * Loads the saved files, then lets the user pick the text menu or the window.
 * Both use the SAME AppController, so data and rules are identical.
 * Tip: in NetBeans you can also set Run > Set Project Configuration > Arguments to "gui"
 * to open the window straight away.
 */
public class Main {

    /** Program entry point. */
    public static void main(String[] args) {
        AppController app = new AppController();
        System.out.println("Welcome to BajetKampus!");
        System.out.println(app.loadData());

        Scanner in = new Scanner(System.in);
        String mode;
        if (args.length > 0) {
            mode = args[0].trim();
        } else {
            System.out.println("How do you want to use BajetKampus?");
            System.out.println("1. Text menu");
            System.out.println("2. Window (GUI)");
            System.out.print("Choose 1 or 2: ");
            mode = in.hasNextLine() ? in.nextLine().trim() : "1";
        }

        if (mode.equals("2") || mode.equalsIgnoreCase("gui")) {
            SwingUtilities.invokeLater(() -> new BajetKampusGUI(app).setVisible(true));
        } else {
            new ConsoleMenu(app, in).run();
            System.out.println("Goodbye!");
        }
    }
}
