# BajetKampus — Class Contract

**Team Jom Kira · Track 8 (Fintech & Personal Finance) · Java + NetBeans + Swing · package `bajetkampus`**
Version 2 · 28 Nov 2026 · replaces the earlier Member 1–4 contract. Roles follow the task division PDF (P1–P4).

> **Golden rule:** the method names, parameters and return types below are fixed. Write code *inside* the
> methods marked `// TODO`, but do not rename, add or remove parameters without telling the whole team,
> because other people's code calls these exact names.

---

## 1. Who owns what

| Person | Focus (from the PDF) | Files you write | TODO steps |
|---|---|---|---|
| **P1** | Core Math & Data | `Expense` (abstract), `FoodExpense`, `TransportExpense`, `OtherExpense`, `ExpenseManager` | P1.1 – P1.7 |
| **P2** | Menu & File Saving | `AppController`, `ConsoleMenu`, `DataStore` + explains the 3 input exceptions | P2.1 – P2.10 |
| **P3** | AI Feature | `AIHelper`, `SpendingAdvisor` (+ `AIServiceException`, already complete) | P3.1 – P3.7 |
| **P4** | Testing, Demo & Pitch | `BajetKampusGUI`, `Main`; runs `SelfTest`; integrates; demo, slides, video edit | P4.1 – P4.8 |

**Already complete, no TODO:** `InvalidAmountException`, `InvalidBudgetException`, `InvalidInputException`,
`AIServiceException`, `SelfTest`. Total: **16 program classes** (minimum is 10) plus `SelfTest`.

## 2. How the pieces connect

```
 ConsoleMenu (P2, Scanner text menu) ─┐
                                      ├─► AppController (P2) ─► ExpenseManager (P1) ─► Expense / FoodExpense /
 BajetKampusGUI (P4, Swing window) ───┘    checks typed text    arrays + all maths      TransportExpense / OtherExpense (P1)
                                           │
                                           ├─► DataStore (P2) ─► budget.txt, expenses.txt, summary.txt
                                           └─► SpendingAdvisor (P3) ─► AIHelper (P3) ─► AI service (config.txt) + ai_log.txt
```

* Both front ends call **only** `AppController`, so the text menu and the window behave the same.
* Only `ExpenseManager` does maths. Front ends never add numbers themselves.
* Only `AIHelper` talks to the AI. Only `DataStore` and `AIHelper` touch files.
* **No `ArrayList`, `LinkedList` or `HashMap` anywhere.** Expenses live in `Expense[]` plus `int count`.

## 3. Classes and fixed signatures

`// TODO P1.4` means "write this method; instructions are in guide step P1.4".
`// done` means it is already written in the starter project.

### P1 — Core Math & Data

#### `Expense`
`public abstract class Expense`
```java
public static final String[] CATEGORIES = {"FOOD", "TRANSPORT", "OTHER"};
protected int id;
protected String description;
protected double amount;
protected String date;
public Expense(int id, String description, double amount, String date)   // TODO P1.1
public int getId()   // done
public String getDescription()   // done
public double getAmount()   // done
public String getDate()   // done
public abstract String getCategory()   // abstract - each child overrides
public boolean isWasted()   // done
public String toString()   // TODO P1.1
public static Expense create(int id, String category, String description, double amount, boolean wasted, String date)   // TODO P1.3
```

#### `FoodExpense`
`public class FoodExpense extends Expense`
```java
private boolean wasted;
public FoodExpense(int id, String description, double amount, boolean wasted, String date)   // TODO P1.2
public String getCategory()   // TODO P1.2
public boolean isWasted()   // TODO P1.2
public String toString()   // TODO P1.2
```

#### `TransportExpense`
`public class TransportExpense extends Expense`
```java
public TransportExpense(int id, String description, double amount, String date)   // done
public String getCategory()   // TODO P1.2
```

#### `OtherExpense`
`public class OtherExpense extends Expense`
```java
public OtherExpense(int id, String description, double amount, String date)   // done
public String getCategory()   // TODO P1.2
```

#### `ExpenseManager`
`public class ExpenseManager`
```java
public static final int START_CAPACITY = 5;
private Expense[] expenses = new Expense[START_CAPACITY];
private int count = 0;
private double budget = 0;
private String weekStart = "";
private int nextId = 1;
public static String twoDp(double value)   // done
public static String money(double value)   // done
public double getBudget()   // done
public String getWeekStart()   // done
public void setWeekStart(String weekStart)   // done
public int getCount()   // done
public int getNextId()   // done
public void setBudget(double amount) throws InvalidBudgetException   // TODO P1.4
public void addExpense(Expense e) throws InvalidAmountException   // TODO P1.4
private void growArray()   // TODO P1.4
public int getCapacity()   // done
public Expense findById(int id)   // TODO P1.5
public boolean deleteExpense(int id)   // TODO P1.5
public Expense[] getAllExpenses()   // TODO P1.5
public double getTotalByCategory(String category)   // TODO P1.6
public double getTotalSpent()   // TODO P1.6
public double getRemaining()   // TODO P1.6
public double getFoodWasteTotal()   // TODO P1.6
public String buildSummary()   // TODO P1.7
public void clearExpenses()   // TODO P1.7
```

### P2 — Menu & File Saving

#### `AppController`
`public class AppController`
```java
private ExpenseManager manager = new ExpenseManager();
private SpendingAdvisor advisor = new SpendingAdvisor();
public ExpenseManager getManager()   // done
public static String today()   // done
public static String mondayOfThisWeek()   // done
public static double parseAmount(String text) throws InvalidInputException   // TODO P2.5
public static String cleanDescription(String text) throws InvalidInputException   // TODO P2.5
public static String parseCategory(String text) throws InvalidInputException   // TODO P2.5
public void setBudget(String amountText) throws InvalidInputException, InvalidBudgetException   // TODO P2.6
public Expense addExpense(String categoryText, String descriptionText, String amountText, boolean wasted) throws InvalidInputException, InvalidAmountException   // TODO P2.6
public boolean deleteExpense(String idText) throws InvalidInputException   // TODO P2.6
public String getSummary()   // done
public String getSpendingTips()   // done
public String loadData()   // done
public String saveData()   // TODO P2.7
public String saveSummaryReport()   // TODO P2.7
public String startNewWeek()   // TODO P2.7
```

#### `ConsoleMenu`
`public class ConsoleMenu`
```java
private AppController app;
private Scanner in;
public ConsoleMenu(AppController app, Scanner in)   // done
public void run()   // TODO P2.8
private void printMenu()   // TODO P2.8
private void doSetBudget()   // TODO P2.9
private void doAddExpense()   // TODO P2.9
private void doDeleteExpense()   // TODO P2.10
private void doListExpenses()   // TODO P2.10
```

#### `DataStore`
`public class DataStore`
```java
public static String EXPENSES_FILE = "expenses.txt";
public static String BUDGET_FILE = "budget.txt";
public static String SUMMARY_FILE = "summary.txt";
public static String expenseToLine(Expense e)   // TODO P2.1
public static Expense lineToExpense(String line)   // TODO P2.1
public static boolean saveAll(ExpenseManager m)   // TODO P2.2
public static String loadAll(ExpenseManager m)   // TODO P2.3
public static boolean appendSummary(String summaryText)   // TODO P2.4
```

#### `InvalidAmountException`
`public class InvalidAmountException extends Exception`
```java
public InvalidAmountException(String message)   // done
```

#### `InvalidBudgetException`
`public class InvalidBudgetException extends Exception`
```java
public InvalidBudgetException(String message)   // done
```

#### `InvalidInputException`
`public class InvalidInputException extends Exception`
```java
public InvalidInputException(String message)   // done
```

### P3 — AI Feature

#### `AIHelper`
`public class AIHelper`
```java
public static String CONFIG_FILE = "config.txt";
public static String LOG_FILE = "ai_log.txt";
public static String readConfig(String name)   // TODO P3.1
public static String escapeJson(String text)   // TODO P3.2
public static String buildRequestJson(String model, String prompt)   // TODO P3.2
public static String extractContent(String json)   // TODO P3.3
public static String ask(String prompt) throws AIServiceException   // TODO P3.4
private static String readAll(InputStream stream) throws IOException   // done
public static void logReply(String prompt, String reply)   // TODO P3.4
```

#### `SpendingAdvisor`
`public class SpendingAdvisor`
```java
public String buildPrompt(ExpenseManager m)   // TODO P3.5
public String getOfflineTips(ExpenseManager m)   // TODO P3.6
public String getTips(ExpenseManager m)   // TODO P3.7
```

#### `AIServiceException`
`public class AIServiceException extends Exception`
```java
public AIServiceException(String message)   // done
```

### P4 — Testing, Demo & Pitch

#### `BajetKampusGUI`
`public class BajetKampusGUI extends JFrame`
```java
private AppController app;
private JTextField budgetField = new JTextField(6);
private JLabel budgetLabel = new JLabel();
private JLabel spentLabel = new JLabel();
private JLabel remainingLabel = new JLabel();
private JLabel wasteLabel = new JLabel();
private JComboBox<String> categoryBox = new JComboBox<>(Expense.CATEGORIES);
private JTextField descriptionField = new JTextField(14);
private JTextField amountField = new JTextField(6);
private JCheckBox wastedBox = new JCheckBox("Thrown away (wasted)");
private DefaultTableModel tableModel = new DefaultTableModel(
private JTable table = new JTable(tableModel);
private JTextArea outputArea = new JTextArea(12, 60);
private JButton aiButton = new JButton("Get AI tips");
public BajetKampusGUI(AppController app)   // done
private void buildLayout()   // done
private void refreshDashboard()   // TODO P4.1
private void onSetBudget()   // TODO P4.2
private void onAddExpense()   // TODO P4.3
private void onDeleteSelected()   // TODO P4.4
private void onShowSummary()   // TODO P4.5
private void onSaveReport()   // TODO P4.5
private void onAiTips()   // TODO P4.6
private void onExit()   // TODO P4.7
private void showError(String title, String message)   // done
```

#### `Main`
`public class Main`
```java
public static void main(String[] args)   // TODO P4.8
```

#### `SelfTest` — complete, do not edit
```java
public static void main(String[] args)   // right-click > Run File: prints PASS/FAIL for every guide step
```

## 4. Custom exceptions: who throws, who catches

| Exception | Thrown by | When | Caught by |
|---|---|---|---|
| `InvalidBudgetException` | `ExpenseManager.setBudget` | budget ≤ 0 | `ConsoleMenu.doSetBudget`, `BajetKampusGUI.onSetBudget` |
| `InvalidAmountException` | `ExpenseManager.addExpense` | amount ≤ 0 | `ConsoleMenu.doAddExpense`, `BajetKampusGUI.onAddExpense` |
| `InvalidInputException` | `AppController.parseAmount / cleanDescription / parseCategory / deleteExpense` | letters instead of a number, empty description, comma in description, description over 40 characters, unknown category, bad ID | every `ConsoleMenu.do...` and `BajetKampusGUI.on...` method |
| `AIServiceException` | `AIHelper.ask` | no config.txt or key, no internet, server error, unreadable reply | `SpendingAdvisor.getTips` (shows offline tips) |

`DataStore.loadAll` also catches `InvalidAmountException` and `InvalidBudgetException` itself, so a broken save file
skips bad lines instead of crashing.

## 5. Data files (all in the project folder)

| File | Written by | Line format | Example line |
|---|---|---|---|
| `budget.txt` | `DataStore.saveAll` | `BUD,amount,weekStart` | `BUD,100.00,2026-12-07` |
| `expenses.txt` | `DataStore.saveAll` | `EXP,id,CATEGORY,description,amount,wasted,date` | `EXP,2,FOOD,Chicken rice,7.00,true,2026-12-07` |
| `summary.txt` | `DataStore.appendSummary` | the summary text block, then a blank line (appended, never overwritten) | `=== BajetKampus Weekly Summary ===` |
| `ai_log.txt` | `AIHelper.logReply` | `[yyyy-MM-dd HH:mm] PROMPT: ... \| REPLY: ...` (new lines become ` / `) | `[2026-12-08 14:03] PROMPT: I am a university student... \| REPLY: 1. ... / 2. ...` |
| `config.txt` | **you, by hand** — never shared | `AI_API_KEY=...`, `AI_API_URL=...`, `AI_MODEL=...` (3 lines) | copy `config_example.txt` |

Rules: lines starting with `#` are comments and are skipped. Amounts always use a dot and 2 decimals.
`wasted` is `true`/`false` and can only be `true` for FOOD. Descriptions cannot contain commas.
`.gitignore` keeps `config.txt` out of GitHub. The other `.txt` files are created by the app and **are** submitted
(the brief asks for the data files), so the final zip holds the files from the last demo run.

## 6. Demo script and the exact numbers it must show

Budget **RM100**, then add these six expenses in this order:

| ID | Category | Description | Amount | Wasted? |
|---|---|---|---|---|
| 1 | FOOD | Nasi lemak | 4.50 | no |
| 2 | FOOD | Chicken rice | 7.00 | **yes** |
| 3 | TRANSPORT | Grab to Mid Valley | 12.80 | – |
| 4 | FOOD | Roti canai | 3.20 | **yes** |
| 5 | OTHER | Printing notes | 5.50 | – |
| 6 | TRANSPORT | LRT top-up | 10.00 | – |

Expected: **Food RM14.70 · Transport RM22.80 · Other RM5.50 · Total spent RM43.00 · Remaining RM57.00 ·
Food wasted RM10.20 (69% of food spending)**. The array grows from 5 to 10 slots when expense #6 is added.
Offline tip 1 names **Transport (RM22.80)** as the biggest cost. These numbers are checked by `SelfTest`.

## 7. Definition of done

1. `SelfTest` prints **42 PASS, 0 FAIL** (P1: 18, P2: 14, P3: 10).
2. The demo script gives the numbers above in **both** the text menu and the window.
3. Every row of the Tests tab in the team spreadsheet is marked Pass.
4. Every class and key method has a comment (the starter already has them; keep them accurate).
5. The zip `GroupNo_T8_BajetKampus.zip` contains the project, `config_example.txt`, `README.md` and the
   `.txt` data files from the final demo run (`budget.txt`, `expenses.txt`, `summary.txt`, `ai_log.txt`),
   and **does not** contain `config.txt` or any real key.
