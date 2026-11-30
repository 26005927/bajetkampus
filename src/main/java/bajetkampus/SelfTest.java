package bajetkampus;

import com.sun.net.httpserver.HttpServer;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Scanner;

/**
 * SelfTest - automatic checks for every person's code. Already complete; do not edit.
 * Owner: P4 runs it before every handover (everyone may run it).
 *
 * How to run in NetBeans: right-click SelfTest.java > Run File.
 * It uses its own selftest_*.txt files, so your real budget.txt / expenses.txt are never touched.
 * Each line says PASS or FAIL. A FAIL tells you which guide step to look at.
 */
public class SelfTest {

    private static int pass = 0;
    private static int fail = 0;

    /** The demo script data. Same numbers as the guide and the spreadsheet. */
    static final String[][] DEMO = {
        // category, description, amount, wasted
        {"FOOD", "Nasi lemak", "4.50", "false"},
        {"FOOD", "Chicken rice", "7.00", "true"},
        {"TRANSPORT", "Grab to Mid Valley", "12.80", "false"},
        {"FOOD", "Roti canai", "3.20", "true"},
        {"OTHER", "Printing notes", "5.50", "false"},
        {"TRANSPORT", "LRT top-up", "10.00", "false"},
    };

    public static void main(String[] args) {
        DataStore.EXPENSES_FILE = "selftest_expenses.txt";
        DataStore.BUDGET_FILE = "selftest_budget.txt";
        DataStore.SUMMARY_FILE = "selftest_summary.txt";
        AIHelper.CONFIG_FILE = "selftest_config.txt";
        AIHelper.LOG_FILE = "selftest_ai_log.txt";
        cleanUp();

        int[] before = new int[2];
        section("P1 - Core Math & Data", before);
        testP1();
        report("P1", before);

        section("P2 - Menu & File Saving", before);
        testP2();
        report("P2", before);

        section("P3 - AI Feature", before);
        testP3();
        report("P3", before);

        cleanUp();
        System.out.println();
        System.out.println("TOTAL: " + pass + " PASS, " + fail + " FAIL");
        System.out.println("P4: also run the GUI by hand (Tests tab in the team spreadsheet).");
    }

    // ------------------------------------------------------------------ P1
    static void testP1() {
        check("P1.2 FoodExpense category and wasted flag", () -> {
            Expense e = Expense.create(2, "FOOD", "Chicken rice", 7.00, true, "2026-12-07");
            return e instanceof FoodExpense && e.getCategory().equals("FOOD") && e.isWasted();
        });
        check("P1.2 TransportExpense can never be wasted", () -> {
            Expense e = Expense.create(3, "TRANSPORT", "Grab to Mid Valley", 12.80, true, "2026-12-07");
            return e instanceof TransportExpense && !e.isWasted();
        });
        check("P1.3 unknown category gives null", () ->
            Expense.create(9, "DRINKS", "Teh", 2.00, false, "2026-12-07") == null);
        check("P1.1/P1.2 toString shows [WASTED]", () ->
            Expense.create(2, "FOOD", "Chicken rice", 7.00, true, "2026-12-07").toString()
                .equals("#2 FOOD - Chicken rice - RM7.00 (2026-12-07) [WASTED]"));

        ExpenseManager m = demoManager();
        check("P1.4 six expenses stored, array grew from 5 to 10", () ->
            m.getCount() == 6 && m.getCapacity() == 10);
        check("P1.6 Food total RM14.70", () -> same(m.getTotalByCategory("FOOD"), 14.70));
        check("P1.6 Transport total RM22.80", () -> same(m.getTotalByCategory("TRANSPORT"), 22.80));
        check("P1.6 Other total RM5.50", () -> same(m.getTotalByCategory("OTHER"), 5.50));
        check("P1.6 Total spent RM43.00", () -> same(m.getTotalSpent(), 43.00));
        check("P1.6 Remaining RM57.00", () -> same(m.getRemaining(), 57.00));
        check("P1.6 Food wasted RM10.20", () -> same(m.getFoodWasteTotal(), 10.20));
        check("P1.7 summary has Remaining RM57.00", () ->
            m.buildSummary().contains("Remaining     : RM57.00"));
        check("P1.4 budget 0 throws InvalidBudgetException", () -> {
            try { new ExpenseManager().setBudget(0); return false; }
            catch (InvalidBudgetException ex) { return true; }
        });
        check("P1.4 amount -5 throws InvalidAmountException", () -> {
            try {
                new ExpenseManager().addExpense(Expense.create(1, "FOOD", "x", -5, false, "2026-12-07"));
                return false;
            } catch (InvalidAmountException ex) { return true; }
        });
        check("P1.5 findById(3) finds the Grab ride", () ->
            m.findById(3) != null && m.findById(3).getDescription().equals("Grab to Mid Valley"));
        check("P1.5 delete #6 -> 5 left, remaining RM67.00", () ->
            m.deleteExpense(6) && m.getCount() == 5 && same(m.getRemaining(), 67.00));
        check("P1.5 delete #99 returns false", () -> !m.deleteExpense(99));
        check("P1.7 clearExpenses keeps budget", () -> {
            m.clearExpenses();
            return m.getCount() == 0 && same(m.getBudget(), 100.00);
        });
    }

    // ------------------------------------------------------------------ P2
    static void testP2() {
        check("P2.1 expenseToLine format", () ->
            DataStore.expenseToLine(Expense.create(1, "FOOD", "Nasi lemak", 4.5, false, "2026-12-07"))
                .equals("EXP,1,FOOD,Nasi lemak,4.50,false,2026-12-07"));
        check("P2.1 lineToExpense reads a wasted food line", () -> {
            Expense e = DataStore.lineToExpense("EXP,2,FOOD,Chicken rice,7.00,true,2026-12-07");
            return e != null && e.getId() == 2 && e.isWasted() && same(e.getAmount(), 7.00);
        });
        check("P2.1 broken lines give null", () ->
            DataStore.lineToExpense("EXP,x,FOOD,a,abc,false,2026-12-07") == null
                && DataStore.lineToExpense("hello") == null);
        check("P2.5 parseAmount(\"abc\") throws InvalidInputException", () -> {
            try { AppController.parseAmount("abc"); return false; }
            catch (InvalidInputException ex) { return true; }
        });
        check("P2.5 description with a comma is rejected", () -> {
            try { AppController.cleanDescription("rice, egg"); return false; }
            catch (InvalidInputException ex) { return true; }
        });
        check("P2.5 parseCategory(\"2\") is TRANSPORT", () -> {
            try { return AppController.parseCategory("2").equals("TRANSPORT"); }
            catch (InvalidInputException ex) { return false; }
        });

        AppController app = new AppController();
        check("P2.6 demo through AppController: remaining RM57.00", () -> {
            app.setBudget("100");
            for (int i = 0; i < DEMO.length; i++) {
                app.addExpense(DEMO[i][0], DEMO[i][1], DEMO[i][2], DEMO[i][3].equals("true"));
            }
            return app.getManager().getCount() == 6 && same(app.getManager().getRemaining(), 57.00);
        });
        check("P2.6 budget \"0\" throws InvalidBudgetException", () -> {
            try { app.setBudget("0"); return false; }
            catch (InvalidBudgetException ex) { return true; }
        });
        check("P2.6 amount \"-5\" throws InvalidAmountException", () -> {
            try { app.addExpense("3", "Test", "-5", false); return false; }
            catch (InvalidAmountException ex) { return true; }
        });
        check("P2.6 wasted is ignored for TRANSPORT", () -> {
            Expense e = app.addExpense("TRANSPORT", "Bus", "1.00", true);
            boolean ok = !e.isWasted();
            app.deleteExpense(String.valueOf(e.getId()));
            return ok;
        });
        check("P2.2/P2.3 save, then reload into a new app", () -> {
            app.saveData();
            AppController again = new AppController();
            String msg = again.loadData();
            return msg.equals("Loaded budget RM100.00 and 6 expenses (0 broken lines skipped).")
                && same(again.getManager().getFoodWasteTotal(), 10.20)
                && same(again.getManager().getRemaining(), 57.00);
        });
        check("P2.3 a broken line is skipped, not a crash", () -> {
            PrintWriter out = new PrintWriter(new FileWriter(DataStore.EXPENSES_FILE, true));
            out.println("EXP,7,FOOD,oops,abc,false,2026-12-08");
            out.close();
            String msg = new AppController().loadData();
            return msg.equals("Loaded budget RM100.00 and 6 expenses (1 broken lines skipped).");
        });
        check("P2.4/P2.7 summary report written to file", () -> {
            app.saveSummaryReport();
            String text = new String(Files.readAllBytes(new File(DataStore.SUMMARY_FILE).toPath()),
                    StandardCharsets.UTF_8);
            return text.contains("Remaining     : RM57.00") && text.contains("Food wasted   : RM10.20");
        });
        check("P2.8-P2.10 text menu runs the demo script", () -> {
            String input = "1\n100\n"
                + "2\n1\nNasi lemak\n4.50\nn\n"
                + "2\n1\nChicken rice\n7.00\ny\n"
                + "2\n2\nGrab to Mid Valley\n12.80\n"
                + "2\n1\nRoti canai\n3.20\ny\n"
                + "2\n3\nPrinting notes\n5.50\n"
                + "2\n2\nLRT top-up\n10.00\n"
                + "2\n1\nTest\nabc\nn\n"
                + "9\n5\n0\n";
            String out = runMenu(input);
            return out.contains("Remaining     : RM57.00")
                && out.contains("Food wasted   : RM10.20")
                && out.contains("Input error: \"abc\" is not a number.")
                && out.contains("Invalid choice.");
        });
    }

    // ------------------------------------------------------------------ P3
    static void testP3() {
        check("P3.2 escapeJson handles quotes and new lines", () ->
            AIHelper.escapeJson("say \"hi\"\nok").equals("say \\\"hi\\\"\\nok"));
        check("P3.2 buildRequestJson format", () ->
            AIHelper.buildRequestJson("m1", "Hi").equals(
                "{\"model\":\"m1\",\"messages\":[{\"role\":\"user\",\"content\":\"Hi\"}],\"max_tokens\":300}"));
        check("P3.3 extractContent reads a typical reply", () -> {
            String json = "{\"id\":\"x\",\"choices\":[{\"index\":0,\"message\":{\"role\":\"assistant\","
                + "\"content\":\"1. Cook at home.\\n2. Say \\\"no\\\" to waste.\"}}]}";
            return "1. Cook at home.\n2. Say \"no\" to waste.".equals(AIHelper.extractContent(json));
        });
        check("P3.3 extractContent gives null for \"content\": null", () ->
            AIHelper.extractContent("{\"content\": null}") == null);

        ExpenseManager m = demoManager();
        SpendingAdvisor advisor = new SpendingAdvisor();
        check("P3.5 buildPrompt uses the Java totals", () ->
            advisor.buildPrompt(m).equals(EXPECTED_PROMPT));
        check("P3.6 offline tips for the demo week", () ->
            advisor.getOfflineTips(m).equals(EXPECTED_OFFLINE_TIPS));

        check("P3.4 no config.txt -> AIServiceException", () -> {
            try { AIHelper.ask("hi"); return false; }
            catch (AIServiceException ex) { return ex.getMessage().equals("No API key found in config.txt."); }
        });
        check("P3.7 fallback message when AI is unavailable", () ->
            advisor.getTips(m).equals("AI is unavailable right now: No API key found in config.txt.\n"
                + "Your budget tracker still works. Offline tips instead:\n" + EXPECTED_OFFLINE_TIPS));
        check("P3.1/P3.4 'no internet' -> AIServiceException", () -> {
            writeConfig("http://127.0.0.1:9/v1/chat/completions");   // nothing listens on port 9
            try { AIHelper.ask("hi"); return false; }
            catch (AIServiceException ex) { return ex.getMessage().startsWith("Cannot reach the AI service"); }
        });
        check("P3.4 full request to a fake AI server + ai_log.txt", () -> {
            HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
            server.createContext("/v1/chat/completions", exchange -> {
                String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
                boolean okRequest = body.contains("\"model\":\"test-model\"")
                    && "Bearer test-key".equals(exchange.getRequestHeaders().getFirst("Authorization"));
                String reply = okRequest
                    ? "{\"choices\":[{\"message\":{\"role\":\"assistant\",\"content\":\"1. Tip A\\n2. Tip B\"}}]}"
                    : "{\"error\":\"bad request\"}";
                byte[] bytes = reply.getBytes(StandardCharsets.UTF_8);
                exchange.sendResponseHeaders(okRequest ? 200 : 400, bytes.length);
                OutputStream os = exchange.getResponseBody();
                os.write(bytes);
                os.close();
            });
            server.start();
            try {
                writeConfig("http://127.0.0.1:" + server.getAddress().getPort() + "/v1/chat/completions");
                String tips = advisor.getTips(m);
                String log = new String(Files.readAllBytes(new File(AIHelper.LOG_FILE).toPath()),
                        StandardCharsets.UTF_8);
                return tips.equals("AI spending tips:\n1. Tip A\n2. Tip B")
                    && log.contains("| REPLY: 1. Tip A / 2. Tip B");
            } finally {
                server.stop(0);
            }
        });
    }

    static final String EXPECTED_PROMPT =
        "I am a university student in Malaysia tracking a weekly budget. Budget: RM100.00. "
        + "Spent this week - Food: RM14.70, Transport: RM22.80, Other: RM5.50. "
        + "Total spent: RM43.00. Remaining: RM57.00. Food bought but thrown away: RM10.20. "
        + "Give exactly two short, practical money-saving tips for a student, numbered 1 and 2. "
        + "Use only the numbers given; do not recalculate them.";

    static final String EXPECTED_OFFLINE_TIPS =
        "1. Transport is your biggest cost (RM22.80). Use the campus shuttle bus or share rides "
        + "instead of e-hailing alone.\n"
        + "2. You threw away food worth RM10.20 (69% of your food spending). Buy smaller portions "
        + "or share meals to waste less (SDG 12).";

    // ------------------------------------------------------------------ helpers

    /** Builds the RM100 demo week directly on ExpenseManager (dates fixed to 7-8 Dec 2026). */
    static ExpenseManager demoManager() {
        ExpenseManager m = new ExpenseManager();
        try {
            m.setBudget(100);
            m.setWeekStart("2026-12-07");
            for (int i = 0; i < DEMO.length; i++) {
                String date = i < 3 ? "2026-12-07" : "2026-12-08";
                m.addExpense(Expense.create(i + 1, DEMO[i][0], DEMO[i][1],
                        Double.parseDouble(DEMO[i][2]), DEMO[i][3].equals("true"), date));
            }
        } catch (Exception ex) {
            // a missing step shows up as FAIL in the checks
        }
        return m;
    }

    static String runMenu(String input) {
        PrintStream original = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        System.setOut(new PrintStream(captured, true));
        try {
            new ConsoleMenu(new AppController(), new Scanner(input)).run();
        } finally {
            System.setOut(original);
        }
        return captured.toString();
    }

    static void writeConfig(String url) throws IOException {
        PrintWriter out = new PrintWriter(new FileWriter(AIHelper.CONFIG_FILE));
        out.println("AI_API_KEY=test-key");
        out.println("AI_API_URL=" + url);
        out.println("AI_MODEL=test-model");
        out.close();
    }

    static boolean same(double a, double b) {
        return Math.abs(a - b) < 0.005;
    }

    interface Check {
        boolean run() throws Exception;
    }

    static void check(String name, Check c) {
        boolean ok;
        try {
            ok = c.run();
        } catch (Throwable t) {
            ok = false;
            name += "  (crashed: " + t + ")";
        }
        if (ok) {
            pass++;
            System.out.println("  PASS  " + name);
        } else {
            fail++;
            System.out.println("  FAIL  " + name);
        }
    }

    static void section(String title, int[] before) {
        before[0] = pass;
        before[1] = fail;
        System.out.println();
        System.out.println("== " + title + " ==");
    }

    static void report(String who, int[] before) {
        System.out.println("  -> " + who + ": " + (pass - before[0]) + " PASS, " + (fail - before[1]) + " FAIL");
    }

    static void cleanUp() {
        String[] files = {DataStore.EXPENSES_FILE, DataStore.BUDGET_FILE, DataStore.SUMMARY_FILE,
            AIHelper.CONFIG_FILE, AIHelper.LOG_FILE};
        for (int i = 0; i < files.length; i++) {
            new File(files[i]).delete();
        }
    }
}
