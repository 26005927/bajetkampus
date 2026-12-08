package bajetkampus;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RoundRectangle2D;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicScrollBarUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

/**
 * BajetKampusGUI - modern Swing desktop interface inspired by editorial fintech dashboards.
 * Owner: P4 (Testing, Demo & Pitch)
 *
 * Strictly follows the architecture contract:
 * - Zero Java Collections (plain arrays only) and zero external libraries.
 * - Every calculation, validation, file operation and AI request goes through AppController.
 */
public class BajetKampusGUI extends JFrame {

    // ===== MONARCH-INSPIRED WARM EDITORIAL PALETTE =====
    private static final Color BG_CANVAS = new Color(246, 245, 241);       // #F6F5F1 warm stone
    private static final Color BG_SIDEBAR = new Color(255, 255, 255);      // #FFFFFF
    private static final Color BG_CARD = new Color(255, 255, 255);         // #FFFFFF
    private static final Color BG_SUBTLE = new Color(248, 247, 244);       // #F8F7F4
    private static final Color BORDER_LIGHT = new Color(234, 230, 223);    // #EAE6DF
    private static final Color BORDER_DIVIDER = new Color(242, 239, 234);  // #F2EFEA

    private static final Color ACCENT = new Color(241, 90, 36);            // #F15A24 coral-orange
    private static final Color ACCENT_HOVER = new Color(217, 75, 24);      // #D94B18
    private static final Color ACCENT_SOFT = new Color(255, 242, 236);     // #FFF2EC

    private static final Color TEXT_PRIMARY = new Color(29, 27, 24);       // #1D1B18
    private static final Color TEXT_SECONDARY = new Color(107, 102, 94);   // #6B665E
    private static final Color TEXT_MUTED = new Color(154, 148, 138);      // #9A948A

    private static final Color CAT_FOOD = new Color(241, 90, 36);          // coral
    private static final Color CAT_FOOD_BG = new Color(255, 241, 235);
    private static final Color CAT_FOOD_TXT = new Color(194, 65, 12);

    private static final Color CAT_TRANSPORT = new Color(37, 99, 235);     // ocean blue
    private static final Color CAT_TRANSPORT_BG = new Color(239, 246, 255);
    private static final Color CAT_TRANSPORT_TXT = new Color(29, 78, 216);

    private static final Color CAT_OTHER = new Color(217, 119, 6);         // warm amber
    private static final Color CAT_OTHER_BG = new Color(255, 251, 235);
    private static final Color CAT_OTHER_TXT = new Color(180, 83, 9);

    private static final Color GREEN = new Color(21, 128, 61);             // #15803D
    private static final Color GREEN_BG = new Color(240, 253, 244);
    private static final Color RED = new Color(220, 38, 38);               // #DC2626
    private static final Color RED_BG = new Color(254, 242, 242);

    // ===== TYPOGRAPHY =====
    private static final String SANS = "Segoe UI";
    private static final String SERIF = "Georgia";
    private static final Font FONT_BRAND = new Font(SERIF, Font.BOLD, 18);
    private static final Font FONT_PAGE_TITLE = new Font(SERIF, Font.BOLD, 23);
    private static final Font FONT_CARD_TITLE = new Font(SANS, Font.BOLD, 15);
    private static final Font FONT_MICRO = new Font(SANS, Font.BOLD, 10);
    private static final Font FONT_KPI_VALUE = new Font(SANS, Font.BOLD, 22);
    private static final Font FONT_BODY = new Font(SANS, Font.PLAIN, 13);
    private static final Font FONT_BODY_BOLD = new Font(SANS, Font.BOLD, 13);
    private static final Font FONT_SMALL = new Font(SANS, Font.PLAIN, 12);
    private static final Font FONT_SMALL_BOLD = new Font(SANS, Font.BOLD, 12);
    private static final Font FONT_MONO = new Font("Consolas", Font.PLAIN, 12);

    private static final String CARD_OVERVIEW = "OVERVIEW";
    private static final String CARD_ADVISOR = "ADVISOR";

    // ===== BACKEND CONTROLLER =====
    private AppController app;

    // ===== HEADER & NAVIGATION =====
    private JLabel pageTitleLabel = new JLabel("Spending Overview");
    private JLabel weekBadgeLabel = new JLabel();
    private RoundedTextField budgetField = new RoundedTextField("100.00", 7);
    private NavButton navOverviewBtn;
    private NavButton navAdvisorBtn;
    private CardLayout mainCards = new CardLayout();
    private JPanel mainCardPanel = new JPanel(mainCards);

    // ===== KPI CARDS =====
    private JLabel budgetLabel = new JLabel("RM0.00");
    private JLabel budgetSubLabel = new JLabel("Weekly target");
    private JLabel spentLabel = new JLabel("RM0.00");
    private JLabel spentSubLabel = new JLabel("0% of budget used");
    private JLabel remainingLabel = new JLabel("RM0.00");
    private JLabel remainingSubLabel = new JLabel("0 expenses recorded");
    private JLabel wasteLabel = new JLabel("RM0.00");
    private JLabel wasteSubLabel = new JLabel("0% of food spend");
    private ProgressMeter budgetMeter = new ProgressMeter(ACCENT);

    // ===== DONUT CHART & CATEGORY BREAKDOWN =====
    private DonutChartPanel donutPanel = new DonutChartPanel();
    private JLabel foodLegendAmt = new JLabel("RM0.00");
    private JLabel foodLegendPct = new JLabel("0%");
    private ProgressMeter foodBar = new ProgressMeter(CAT_FOOD);
    private JLabel transportLegendAmt = new JLabel("RM0.00");
    private JLabel transportLegendPct = new JLabel("0%");
    private ProgressMeter transportBar = new ProgressMeter(CAT_TRANSPORT);
    private JLabel otherLegendAmt = new JLabel("RM0.00");
    private JLabel otherLegendPct = new JLabel("0%");
    private ProgressMeter otherBar = new ProgressMeter(CAT_OTHER);
    private JLabel wasteCalloutLabel = new JLabel();
    private JLabel countPillLabel = new JLabel("0 expenses");

    // ===== ADD-EXPENSE FORM =====
    private JComboBox<String> categoryBox = new JComboBox<>(Expense.CATEGORIES);
    private RoundedTextField descriptionField = new RoundedTextField("e.g. Nasi lemak", 16);
    private RoundedTextField amountField = new RoundedTextField("4.50", 6);
    private JCheckBox wastedBox = new JCheckBox("Thrown away (wasted)");

    // ===== TRANSACTIONS TABLE =====
    private DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "CATEGORY", "DESCRIPTION", "DATE", "WASTED", "AMOUNT"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private JTable table = new JTable(tableModel);

    // ===== RIGHT INSIGHTS CARD (SUMMARY / AI TIPS) =====
    private CardLayout rightCards = new CardLayout();
    private JPanel rightCardContent = new JPanel(rightCards);
    private TabButton tabSummaryBtn;
    private TabButton tabAiBtn;
    private JLabel[] summaryVals = new JLabel[7];
    private JTextArea outputArea = new JTextArea();
    private JTextArea advisorSummaryArea = new JTextArea();
    private JTextArea advisorTipsArea = new JTextArea();
    private PillButton aiButton;
    private PillButton advisorAiButton;
    private JLabel statusLabel = new JLabel("Ready");

    /** Builds the window, shows the loaded data, and saves when the window closes. */
    public BajetKampusGUI(AppController app) {
        super("BajetKampus — Weekly Budget Tracker");
        this.app = app;
        configureGlobalLook();
        buildLayout();
        refreshDashboard();
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                onExit();
            }
        });
        setMinimumSize(new Dimension(1120, 760));
        setPreferredSize(new Dimension(1280, 860));
        pack();
        setLocationRelativeTo(null);
    }

    private void configureGlobalLook() {
        UIManager.put("OptionPane.background", BG_CARD);
        UIManager.put("Panel.background", BG_CARD);
        UIManager.put("OptionPane.messageFont", FONT_BODY);
        UIManager.put("OptionPane.buttonFont", FONT_SMALL_BOLD);
    }

    /** Places every component and connects each button to its on...() method. */
    private void buildLayout() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(BG_CANVAS);

        root.add(buildSidebar(), BorderLayout.WEST);

        JPanel rightMain = new JPanel(new BorderLayout());
        rightMain.setBackground(BG_CANVAS);
        rightMain.add(buildHeaderBar(), BorderLayout.NORTH);

        mainCardPanel.setOpaque(false);
        mainCardPanel.add(buildOverviewPage(), CARD_OVERVIEW);
        mainCardPanel.add(buildAdvisorPage(), CARD_ADVISOR);
        rightMain.add(mainCardPanel, BorderLayout.CENTER);
        rightMain.add(buildStatusBar(), BorderLayout.SOUTH);

        root.add(rightMain, BorderLayout.CENTER);
        setContentPane(root);
    }

    // =========================================================================
    // SIDEBAR
    // =========================================================================

    private JPanel buildSidebar() {
        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setPreferredSize(new Dimension(228, 0));
        sidebar.setBackground(BG_SIDEBAR);
        sidebar.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, BORDER_LIGHT));

        // Brand Header (BorderLayout prevents wrapping)
        JPanel brandPanel = new JPanel(new BorderLayout(10, 0));
        brandPanel.setOpaque(false);
        brandPanel.setBorder(BorderFactory.createEmptyBorder(20, 18, 20, 14));
        JPanel markWrap = new JPanel(new GridBagLayout());
        markWrap.setOpaque(false);
        markWrap.add(new BrandMark());
        brandPanel.add(markWrap, BorderLayout.WEST);

        JPanel brandText = new JPanel();
        brandText.setLayout(new BoxLayout(brandText, BoxLayout.Y_AXIS));
        brandText.setOpaque(false);
        JLabel title = new JLabel("BajetKampus");
        title.setFont(FONT_BRAND);
        title.setForeground(TEXT_PRIMARY);
        JLabel sub = new JLabel("UM Student · SDG 12");
        sub.setFont(new Font(SANS, Font.PLAIN, 11));
        sub.setForeground(TEXT_MUTED);
        sub.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 8));
        brandText.add(title);
        brandText.add(Box.createVerticalStrut(1));
        brandText.add(sub);
        brandPanel.add(brandText, BorderLayout.CENTER);
        sidebar.add(brandPanel, BorderLayout.NORTH);

        // Navigation links
        JPanel navList = new JPanel();
        navList.setLayout(new BoxLayout(navList, BoxLayout.Y_AXIS));
        navList.setOpaque(false);
        navList.setBorder(BorderFactory.createEmptyBorder(4, 12, 12, 12));

        JLabel navHeader = new JLabel("WORKSPACE");
        navHeader.setFont(FONT_MICRO);
        navHeader.setForeground(TEXT_MUTED);
        navHeader.setBorder(BorderFactory.createEmptyBorder(0, 10, 8, 0));
        navHeader.setAlignmentX(Component.LEFT_ALIGNMENT);
        navList.add(navHeader);

        navOverviewBtn = new NavButton("Dashboard", true);
        navAdvisorBtn = new NavButton("Reports & AI Tips", false);

        navOverviewBtn.addActionListener(e -> switchMainView(CARD_OVERVIEW));
        navAdvisorBtn.addActionListener(e -> {
            onShowSummary();
            switchMainView(CARD_ADVISOR);
        });

        navList.add(navOverviewBtn);
        navList.add(Box.createVerticalStrut(4));
        navList.add(navAdvisorBtn);

        navList.add(Box.createVerticalStrut(24));
        JLabel actHeader = new JLabel("QUICK ACTIONS");
        actHeader.setFont(FONT_MICRO);
        actHeader.setForeground(TEXT_MUTED);
        actHeader.setBorder(BorderFactory.createEmptyBorder(0, 10, 8, 0));
        actHeader.setAlignmentX(Component.LEFT_ALIGNMENT);
        navList.add(actHeader);

        NavButton saveNav = new NavButton("Save Data", false);
        saveNav.addActionListener(e -> setStatus(app.saveData()));
        NavButton reportNav = new NavButton("Export Summary", false);
        reportNav.addActionListener(e -> onSaveReport());
        NavButton newWeekNav = new NavButton("Start New Week", false);
        newWeekNav.addActionListener(e -> onStartNewWeek());

        navList.add(saveNav);
        navList.add(Box.createVerticalStrut(4));
        navList.add(reportNav);
        navList.add(Box.createVerticalStrut(4));
        navList.add(newWeekNav);
        navList.add(Box.createVerticalGlue());

        sidebar.add(navList, BorderLayout.CENTER);

        // Bottom track pill
        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.setBorder(BorderFactory.createEmptyBorder(12, 16, 18, 16));
        RoundedCard trackChip = new RoundedCard(10, BG_SUBTLE, BORDER_LIGHT);
        trackChip.setLayout(new BoxLayout(trackChip, BoxLayout.Y_AXIS));
        trackChip.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        JLabel t1 = new JLabel("Track 8 · Fintech");
        t1.setFont(FONT_SMALL_BOLD);
        t1.setForeground(TEXT_PRIMARY);
        JLabel t2 = new JLabel("Team Jom Kira · Group 9");
        t2.setFont(new Font(SANS, Font.PLAIN, 11));
        t2.setForeground(TEXT_SECONDARY);
        t2.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 8));
        trackChip.add(t1);
        trackChip.add(Box.createVerticalStrut(2));
        trackChip.add(t2);
        footer.add(trackChip, BorderLayout.CENTER);
        sidebar.add(footer, BorderLayout.SOUTH);

        return sidebar;
    }

    private void switchMainView(String card) {
        mainCards.show(mainCardPanel, card);
        boolean isOverview = CARD_OVERVIEW.equals(card);
        navOverviewBtn.setActive(isOverview);
        navAdvisorBtn.setActive(!isOverview);
        pageTitleLabel.setText(isOverview ? "Spending Overview" : "Weekly Report & AI Advisor");
    }

    // =========================================================================
    // HEADER BAR
    // =========================================================================

    private JPanel buildHeaderBar() {
        JPanel header = new JPanel(new BorderLayout(16, 0));
        header.setBackground(BG_CANVAS);
        header.setBorder(BorderFactory.createEmptyBorder(14, 24, 10, 24));

        // Left: Page title + Week pill
        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        left.setOpaque(false);
        pageTitleLabel.setFont(FONT_PAGE_TITLE);
        pageTitleLabel.setForeground(TEXT_PRIMARY);
        left.add(pageTitleLabel);

        weekBadgeLabel.setFont(FONT_SMALL_BOLD);
        weekBadgeLabel.setForeground(TEXT_SECONDARY);
        weekBadgeLabel.setOpaque(false);
        RoundedCard weekPill = new RoundedCard(14, BG_CARD, BORDER_LIGHT);
        weekPill.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 4));
        weekPill.add(weekBadgeLabel);
        left.add(weekPill);

        header.add(left, BorderLayout.WEST);

        // Right: Inline budget setter pill
        RoundedCard budgetBar = new RoundedCard(14, BG_CARD, BORDER_LIGHT);
        budgetBar.setLayout(new FlowLayout(FlowLayout.LEFT, 8, 6));
        budgetBar.setBorder(BorderFactory.createEmptyBorder(2, 10, 2, 6));

        JLabel bLbl = new JLabel("Weekly budget (RM)");
        bLbl.setFont(FONT_SMALL_BOLD);
        bLbl.setForeground(TEXT_SECONDARY);
        budgetBar.add(bLbl);

        budgetField.setPreferredSize(new Dimension(84, 30));
        budgetBar.add(budgetField);

        PillButton setBudgetBtn = new PillButton("Set Budget", PillButton.Style.PRIMARY);
        setBudgetBtn.setPreferredSize(new Dimension(98, 30));
        setBudgetBtn.addActionListener(e -> onSetBudget());
        budgetBar.add(setBudgetBtn);

        header.add(budgetBar, BorderLayout.EAST);
        return header;
    }

    // =========================================================================
    // OVERVIEW PAGE (KPIs + DONUT CHART + ADD FORM + TRANSACTIONS / SUMMARY)
    // =========================================================================

    private JPanel buildOverviewPage() {
        JPanel page = new JPanel(new BorderLayout(0, 14));
        page.setOpaque(false);
        page.setBorder(BorderFactory.createEmptyBorder(0, 24, 14, 24));

        // Top stack: KPI row + Donut card + Add Expense bar
        JPanel topStack = new JPanel();
        topStack.setLayout(new BoxLayout(topStack, BoxLayout.Y_AXIS));
        topStack.setOpaque(false);

        JPanel kpiRow = buildKpiRow();
        kpiRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        topStack.add(kpiRow);
        topStack.add(Box.createVerticalStrut(14));

        JPanel chartCard = buildSpendingChartCard();
        chartCard.setAlignmentX(Component.LEFT_ALIGNMENT);
        topStack.add(chartCard);
        topStack.add(Box.createVerticalStrut(14));

        JPanel addCard = buildAddExpenseCard();
        addCard.setAlignmentX(Component.LEFT_ALIGNMENT);
        topStack.add(addCard);

        page.add(topStack, BorderLayout.NORTH);

        // Bottom split: Transactions table (left ~64%) + Summary/AI card (right ~36%)
        JPanel bottomGrid = new JPanel(new GridBagLayout());
        bottomGrid.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.gridy = 0;
        gbc.weighty = 1.0;

        gbc.gridx = 0;
        gbc.weightx = 0.63;
        gbc.insets = new Insets(0, 0, 0, 14);
        bottomGrid.add(buildTransactionsCard(), gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.37;
        gbc.insets = new Insets(0, 0, 0, 0);
        bottomGrid.add(buildRightInsightsCard(), gbc);

        page.add(bottomGrid, BorderLayout.CENTER);
        return page;
    }

    private JPanel buildKpiRow() {
        JPanel row = new JPanel(new GridLayout(1, 4, 14, 0));
        row.setOpaque(false);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 96));

        row.add(makeKpiCard("WEEKLY BUDGET", budgetLabel, budgetSubLabel, TEXT_PRIMARY, null));
        row.add(makeKpiCard("TOTAL SPENT", spentLabel, spentSubLabel, ACCENT, budgetMeter));
        row.add(makeKpiCard("REMAINING", remainingLabel, remainingSubLabel, GREEN, null));
        row.add(makeKpiCard("FOOD WASTED (SDG 12)", wasteLabel, wasteSubLabel, RED, null));
        return row;
    }

    private RoundedCard makeKpiCard(String title, JLabel valLabel, JLabel subLabel,
                                    Color dotColor, ProgressMeter optionalMeter) {
        RoundedCard card = new RoundedCard(14, BG_CARD, BORDER_LIGHT);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(11, 15, 11, 15));

        JPanel head = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        head.setOpaque(false);
        head.setAlignmentX(Component.LEFT_ALIGNMENT);
        head.add(new ColorDot(dotColor, 8));
        JLabel t = new JLabel(title);
        t.setFont(FONT_MICRO);
        t.setForeground(TEXT_MUTED);
        head.add(t);

        valLabel.setFont(FONT_KPI_VALUE);
        valLabel.setForeground(TEXT_PRIMARY);
        valLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        subLabel.setFont(FONT_SMALL);
        subLabel.setForeground(TEXT_SECONDARY);
        subLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(head);
        card.add(Box.createVerticalStrut(6));
        card.add(valLabel);
        card.add(Box.createVerticalStrut(4));
        if (optionalMeter != null) {
            optionalMeter.setAlignmentX(Component.LEFT_ALIGNMENT);
            optionalMeter.setPreferredSize(new Dimension(100, 6));
            optionalMeter.setMaximumSize(new Dimension(Integer.MAX_VALUE, 6));
            card.add(optionalMeter);
            card.add(Box.createVerticalStrut(4));
        }
        card.add(subLabel);
        return card;
    }

    private RoundedCard buildSpendingChartCard() {
        RoundedCard card = new RoundedCard(16, BG_CARD, BORDER_LIGHT);
        card.setLayout(new BorderLayout(18, 0));
        card.setBorder(BorderFactory.createEmptyBorder(13, 18, 13, 18));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 178));

        // Top header strip inside card
        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        JPanel titleBox = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        titleBox.setOpaque(false);
        JLabel micro = new JLabel("SPENDING BY CATEGORY");
        micro.setFont(FONT_MICRO);
        micro.setForeground(ACCENT);
        JLabel sep = new JLabel("·");
        sep.setForeground(TEXT_MUTED);
        JLabel sub = new JLabel("Live category breakdown from ExpenseManager");
        sub.setFont(FONT_SMALL);
        sub.setForeground(TEXT_SECONDARY);
        titleBox.add(micro);
        titleBox.add(sep);
        titleBox.add(sub);
        top.add(titleBox, BorderLayout.WEST);

        countPillLabel.setFont(FONT_SMALL_BOLD);
        countPillLabel.setForeground(TEXT_SECONDARY);
        RoundedCard pill = new RoundedCard(12, BG_SUBTLE, BORDER_LIGHT);
        pill.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 3));
        pill.add(countPillLabel);
        top.add(pill, BorderLayout.EAST);
        card.add(top, BorderLayout.NORTH);

        // Left: Donut chart
        donutPanel.setPreferredSize(new Dimension(156, 130));
        card.add(donutPanel, BorderLayout.WEST);

        // Center: 3 clean Monarch-style category breakdown rows + SDG 12 waste note
        JPanel legend = new JPanel();
        legend.setLayout(new BoxLayout(legend, BoxLayout.Y_AXIS));
        legend.setOpaque(false);
        legend.setBorder(BorderFactory.createEmptyBorder(4, 6, 2, 4));

        legend.add(makeCategoryRow("Food", CAT_FOOD, foodLegendAmt, foodLegendPct, foodBar));
        legend.add(Box.createVerticalStrut(7));
        legend.add(makeCategoryRow("Transport", CAT_TRANSPORT, transportLegendAmt, transportLegendPct, transportBar));
        legend.add(Box.createVerticalStrut(7));
        legend.add(makeCategoryRow("Other", CAT_OTHER, otherLegendAmt, otherLegendPct, otherBar));
        legend.add(Box.createVerticalStrut(7));

        wasteCalloutLabel.setFont(FONT_SMALL);
        wasteCalloutLabel.setForeground(TEXT_SECONDARY);
        wasteCalloutLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        legend.add(wasteCalloutLabel);

        card.add(legend, BorderLayout.CENTER);
        return card;
    }

    private JPanel makeCategoryRow(String name, Color color, JLabel amtLbl,
                                   JLabel pctLbl, ProgressMeter bar) {
        JPanel row = new JPanel(new BorderLayout(12, 0));
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 26));

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));
        left.setOpaque(false);
        left.setPreferredSize(new Dimension(115, 24));
        left.add(new ColorDot(color, 10));
        JLabel n = new JLabel(name);
        n.setFont(FONT_BODY_BOLD);
        n.setForeground(TEXT_PRIMARY);
        left.add(n);
        row.add(left, BorderLayout.WEST);

        JPanel mid = new JPanel(new BorderLayout());
        mid.setOpaque(false);
        mid.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));
        bar.setPreferredSize(new Dimension(120, 8));
        mid.add(bar, BorderLayout.CENTER);
        row.add(mid, BorderLayout.CENTER);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 2));
        right.setOpaque(false);
        right.setPreferredSize(new Dimension(145, 24));
        amtLbl.setFont(FONT_BODY_BOLD);
        amtLbl.setForeground(TEXT_PRIMARY);
        pctLbl.setFont(FONT_SMALL);
        pctLbl.setForeground(TEXT_MUTED);
        right.add(amtLbl);
        right.add(pctLbl);
        row.add(right, BorderLayout.EAST);

        return row;
    }

    private RoundedCard buildAddExpenseCard() {
        RoundedCard card = new RoundedCard(14, BG_CARD, BORDER_LIGHT);
        card.setLayout(new BorderLayout(12, 0));
        card.setBorder(BorderFactory.createEmptyBorder(11, 16, 11, 16));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));

        JPanel leftForm = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        leftForm.setOpaque(false);

        JLabel tag = new JLabel("ADD EXPENSE");
        tag.setFont(FONT_MICRO);
        tag.setForeground(TEXT_MUTED);
        leftForm.add(tag);

        styleComboBox(categoryBox);
        categoryBox.setPreferredSize(new Dimension(124, 34));
        leftForm.add(categoryBox);

        descriptionField.setPreferredSize(new Dimension(210, 34));
        leftForm.add(descriptionField);

        JLabel rmLbl = new JLabel("RM");
        rmLbl.setFont(FONT_SMALL_BOLD);
        rmLbl.setForeground(TEXT_SECONDARY);
        leftForm.add(rmLbl);

        amountField.setPreferredSize(new Dimension(78, 34));
        leftForm.add(amountField);

        wastedBox.setFont(FONT_SMALL);
        wastedBox.setForeground(TEXT_SECONDARY);
        wastedBox.setOpaque(false);
        wastedBox.setFocusPainted(false);
        wastedBox.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        leftForm.add(wastedBox);

        card.add(leftForm, BorderLayout.CENTER);

        PillButton addBtn = new PillButton("+ Add Expense", PillButton.Style.PRIMARY);
        addBtn.setPreferredSize(new Dimension(132, 34));
        addBtn.addActionListener(e -> onAddExpense());
        card.add(addBtn, BorderLayout.EAST);

        // Only food can be wasted, so the checkbox works only when FOOD is selected.
        categoryBox.addActionListener(e -> {
            boolean food = "FOOD".equals(categoryBox.getSelectedItem());
            wastedBox.setEnabled(food);
            wastedBox.setForeground(food ? TEXT_PRIMARY : TEXT_MUTED);
            if (!food) {
                wastedBox.setSelected(false);
            }
        });

        // Allow pressing Enter in amountField to submit quickly
        amountField.addActionListener(e -> onAddExpense());

        return card;
    }

    private RoundedCard buildTransactionsCard() {
        RoundedCard card = new RoundedCard(16, BG_CARD, BORDER_LIGHT);
        card.setLayout(new BorderLayout(0, 10));
        card.setBorder(BorderFactory.createEmptyBorder(16, 18, 14, 18));

        JPanel head = new JPanel(new BorderLayout());
        head.setOpaque(false);
        JLabel title = new JLabel("Transactions");
        title.setFont(FONT_CARD_TITLE);
        title.setForeground(TEXT_PRIMARY);
        head.add(title, BorderLayout.WEST);

        PillButton deleteBtn = new PillButton("Delete Selected", PillButton.Style.DANGER);
        deleteBtn.setPreferredSize(new Dimension(126, 30));
        deleteBtn.addActionListener(e -> onDeleteSelected());
        head.add(deleteBtn, BorderLayout.EAST);
        card.add(head, BorderLayout.NORTH);

        styleTransactionsTable();
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(BG_CARD);
        scroll.setOpaque(false);
        styleScrollPane(scroll);
        card.add(scroll, BorderLayout.CENTER);

        return card;
    }

    private void styleTransactionsTable() {
        table.setRowHeight(36);
        table.setShowVerticalLines(false);
        table.setShowHorizontalLines(true);
        table.setGridColor(BORDER_DIVIDER);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setSelectionBackground(ACCENT_SOFT);
        table.setSelectionForeground(TEXT_PRIMARY);
        table.setBackground(BG_CARD);
        table.setFont(FONT_BODY);
        table.setFillsViewportHeight(true);

        JTableHeader header = table.getTableHeader();
        header.setReorderingAllowed(false);
        header.setBackground(BG_CARD);
        header.setForeground(TEXT_MUTED);
        header.setFont(FONT_MICRO);
        header.setPreferredSize(new Dimension(0, 28));
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_LIGHT));

        DefaultTableCellRenderer headerRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val, boolean sel,
                                                           boolean foc, int row, int col) {
                JLabel l = (JLabel) super.getTableCellRendererComponent(t, val, sel, foc, row, col);
                l.setBackground(BG_CARD);
                l.setForeground(TEXT_MUTED);
                l.setFont(FONT_MICRO);
                l.setBorder(BorderFactory.createEmptyBorder(0, 8, 4, 8));
                l.setHorizontalAlignment(col == 5 ? SwingConstants.RIGHT : SwingConstants.LEFT);
                return l;
            }
        };
        header.setDefaultRenderer(headerRenderer);

        // Column widths (ensures full YYYY-MM-DD date never truncates)
        table.getColumnModel().getColumn(0).setPreferredWidth(38);
        table.getColumnModel().getColumn(0).setMaxWidth(44);
        table.getColumnModel().getColumn(1).setPreferredWidth(104);
        table.getColumnModel().getColumn(2).setPreferredWidth(175);
        table.getColumnModel().getColumn(3).setPreferredWidth(104);
        table.getColumnModel().getColumn(3).setMinWidth(96);
        table.getColumnModel().getColumn(4).setPreferredWidth(76);
        table.getColumnModel().getColumn(5).setPreferredWidth(92);

        // Custom renderers for crisp non-Excel visuals
        table.getColumnModel().getColumn(0).setCellRenderer(new CleanTextRenderer(TEXT_MUTED, FONT_SMALL_BOLD, SwingConstants.LEFT));
        table.getColumnModel().getColumn(1).setCellRenderer(new CategoryPillRenderer());
        table.getColumnModel().getColumn(2).setCellRenderer(new CleanTextRenderer(TEXT_PRIMARY, FONT_BODY_BOLD, SwingConstants.LEFT));
        table.getColumnModel().getColumn(3).setCellRenderer(new CleanTextRenderer(TEXT_SECONDARY, FONT_SMALL, SwingConstants.LEFT));
        table.getColumnModel().getColumn(4).setCellRenderer(new WastedPillRenderer());
        table.getColumnModel().getColumn(5).setCellRenderer(new CleanTextRenderer(TEXT_PRIMARY, FONT_BODY_BOLD, SwingConstants.RIGHT));
    }

    private RoundedCard buildRightInsightsCard() {
        RoundedCard card = new RoundedCard(16, BG_CARD, BORDER_LIGHT);
        card.setLayout(new BorderLayout(0, 12));
        card.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));

        // Segmented toggle header (Summary | AI Tips)
        RoundedCard seg = new RoundedCard(10, BG_SUBTLE, BORDER_LIGHT);
        seg.setLayout(new GridLayout(1, 2, 4, 0));
        seg.setBorder(BorderFactory.createEmptyBorder(3, 3, 3, 3));

        tabSummaryBtn = new TabButton("Summary", true);
        tabAiBtn = new TabButton("AI Tips", false);
        tabSummaryBtn.addActionListener(e -> showRightTab("SUMMARY"));
        tabAiBtn.addActionListener(e -> showRightTab("AI"));
        seg.add(tabSummaryBtn);
        seg.add(tabAiBtn);
        card.add(seg, BorderLayout.NORTH);

        // Summary panel (Monarch bottom-right Summary card style)
        JPanel summaryPanel = new JPanel(new BorderLayout(0, 10));
        summaryPanel.setOpaque(false);

        JPanel rows = new JPanel(new GridLayout(7, 1, 0, 0));
        rows.setOpaque(false);

        String[] labels = {
            "Total transactions", "Food spending", "Transport spending",
            "Other spending", "Total spent", "Remaining budget", "Food wasted (SDG 12)"
        };
        for (int i = 0; i < labels.length; i++) {
            summaryVals[i] = new JLabel("—");
            rows.add(makeSummaryKeyValRow(labels[i], summaryVals[i], i >= 4, i < labels.length - 1));
        }
        summaryPanel.add(rows, BorderLayout.CENTER);

        JPanel summaryBtns = new JPanel(new GridLayout(1, 2, 8, 0));
        summaryBtns.setOpaque(false);
        PillButton saveRepBtn = new PillButton("Save Report", PillButton.Style.SECONDARY);
        saveRepBtn.setPreferredSize(new Dimension(0, 34));
        saveRepBtn.addActionListener(e -> onSaveReport());
        PillButton quickAiBtn = new PillButton("Get AI Tips", PillButton.Style.PRIMARY);
        quickAiBtn.setPreferredSize(new Dimension(0, 34));
        quickAiBtn.addActionListener(e -> {
            showRightTab("AI");
            onAiTips();
        });
        summaryBtns.add(saveRepBtn);
        summaryBtns.add(quickAiBtn);
        summaryPanel.add(summaryBtns, BorderLayout.SOUTH);

        // AI Tips panel
        JPanel aiPanel = new JPanel(new BorderLayout(0, 10));
        aiPanel.setOpaque(false);

        outputArea.setEditable(false);
        outputArea.setFont(FONT_BODY);
        outputArea.setForeground(TEXT_PRIMARY);
        outputArea.setBackground(BG_SUBTLE);
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        outputArea.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        outputArea.setText("Click \"Get AI Tips\" below for two personalised UM student money-saving tips based on your weekly totals (with automatic offline fallback).");

        JScrollPane aiScroll = new JScrollPane(outputArea);
        aiScroll.setBorder(BorderFactory.createLineBorder(BORDER_LIGHT, 1));
        aiPanel.add(aiScroll, BorderLayout.CENTER);

        aiButton = new PillButton("Get AI Spending Tips", PillButton.Style.PRIMARY);
        aiButton.setPreferredSize(new Dimension(0, 34));
        aiButton.addActionListener(e -> onAiTips());
        aiPanel.add(aiButton, BorderLayout.SOUTH);

        rightCardContent.setOpaque(false);
        rightCardContent.add(summaryPanel, "SUMMARY");
        rightCardContent.add(aiPanel, "AI");
        card.add(rightCardContent, BorderLayout.CENTER);

        return card;
    }

    private void showRightTab(String tab) {
        rightCards.show(rightCardContent, tab);
        boolean isSum = "SUMMARY".equals(tab);
        tabSummaryBtn.setActive(isSum);
        tabAiBtn.setActive(!isSum);
    }

    private JPanel makeSummaryKeyValRow(String key, JLabel val, boolean emphasize, boolean bottomRule) {
        JPanel p = new JPanel(new BorderLayout());
        p.setOpaque(false);
        if (bottomRule) {
            p.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_DIVIDER),
                    BorderFactory.createEmptyBorder(4, 2, 4, 2)));
        } else {
            p.setBorder(BorderFactory.createEmptyBorder(4, 2, 4, 2));
        }
        JLabel k = new JLabel(key);
        k.setFont(emphasize ? FONT_SMALL_BOLD : FONT_SMALL);
        k.setForeground(emphasize ? TEXT_PRIMARY : TEXT_SECONDARY);
        val.setFont(FONT_SMALL_BOLD);
        val.setForeground(TEXT_PRIMARY);
        p.add(k, BorderLayout.WEST);
        p.add(val, BorderLayout.EAST);
        return p;
    }

    // =========================================================================
    // DEDICATED REPORTS & AI ADVISOR PAGE
    // =========================================================================

    private JPanel buildAdvisorPage() {
        JPanel page = new JPanel(new GridLayout(1, 2, 16, 0));
        page.setOpaque(false);
        page.setBorder(BorderFactory.createEmptyBorder(0, 24, 16, 24));

        // Left: Weekly Summary Report card
        RoundedCard sumCard = new RoundedCard(16, BG_CARD, BORDER_LIGHT);
        sumCard.setLayout(new BorderLayout(0, 12));
        sumCard.setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));

        JPanel sHead = new JPanel(new BorderLayout());
        sHead.setOpaque(false);
        JLabel sTitle = new JLabel("Weekly Summary Report");
        sTitle.setFont(FONT_CARD_TITLE);
        sTitle.setForeground(TEXT_PRIMARY);
        JLabel sSub = new JLabel("Saved to summary.txt in append mode");
        sSub.setFont(FONT_SMALL);
        sSub.setForeground(TEXT_MUTED);
        JPanel sStack = new JPanel();
        sStack.setLayout(new BoxLayout(sStack, BoxLayout.Y_AXIS));
        sStack.setOpaque(false);
        sStack.add(sTitle);
        sStack.add(sSub);
        sHead.add(sStack, BorderLayout.WEST);
        sumCard.add(sHead, BorderLayout.NORTH);

        advisorSummaryArea.setEditable(false);
        advisorSummaryArea.setFont(FONT_MONO);
        advisorSummaryArea.setForeground(TEXT_PRIMARY);
        advisorSummaryArea.setBackground(BG_SUBTLE);
        advisorSummaryArea.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
        JScrollPane sScroll = new JScrollPane(advisorSummaryArea);
        sScroll.setBorder(BorderFactory.createLineBorder(BORDER_LIGHT, 1));
        sumCard.add(sScroll, BorderLayout.CENTER);

        JPanel sBtns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        sBtns.setOpaque(false);
        PillButton refreshBtn = new PillButton("Refresh Summary", PillButton.Style.SECONDARY);
        refreshBtn.setPreferredSize(new Dimension(138, 34));
        refreshBtn.addActionListener(e -> onShowSummary());
        PillButton exportBtn = new PillButton("Save to summary.txt", PillButton.Style.PRIMARY);
        exportBtn.setPreferredSize(new Dimension(156, 34));
        exportBtn.addActionListener(e -> onSaveReport());
        sBtns.add(refreshBtn);
        sBtns.add(exportBtn);
        sumCard.add(sBtns, BorderLayout.SOUTH);

        // Right: AI Spending Advisor card
        RoundedCard aiCard = new RoundedCard(16, BG_CARD, BORDER_LIGHT);
        aiCard.setLayout(new BorderLayout(0, 12));
        aiCard.setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));

        JPanel aStack = new JPanel();
        aStack.setLayout(new BoxLayout(aStack, BoxLayout.Y_AXIS));
        aStack.setOpaque(false);
        JLabel aTitle = new JLabel("AI Spending Advisor");
        aTitle.setFont(FONT_CARD_TITLE);
        aTitle.setForeground(TEXT_PRIMARY);
        JLabel aSub = new JLabel("Powered by ILMU API · Automatic rule-based offline fallback");
        aSub.setFont(FONT_SMALL);
        aSub.setForeground(TEXT_MUTED);
        aStack.add(aTitle);
        aStack.add(aSub);
        aiCard.add(aStack, BorderLayout.NORTH);

        advisorTipsArea.setEditable(false);
        advisorTipsArea.setFont(new Font(SANS, Font.PLAIN, 14));
        advisorTipsArea.setForeground(TEXT_PRIMARY);
        advisorTipsArea.setBackground(BG_SUBTLE);
        advisorTipsArea.setLineWrap(true);
        advisorTipsArea.setWrapStyleWord(true);
        advisorTipsArea.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
        advisorTipsArea.setText("Click \"Get AI Spending Tips\" to analyse your current week's spending and SDG 12 food waste.");
        JScrollPane aScroll = new JScrollPane(advisorTipsArea);
        aScroll.setBorder(BorderFactory.createLineBorder(BORDER_LIGHT, 1));
        aiCard.add(aScroll, BorderLayout.CENTER);

        JPanel aBtns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        aBtns.setOpaque(false);
        advisorAiButton = new PillButton("Get AI Spending Tips", PillButton.Style.PRIMARY);
        advisorAiButton.setPreferredSize(new Dimension(168, 34));
        advisorAiButton.addActionListener(e -> onAiTips());
        aBtns.add(advisorAiButton);
        aiCard.add(aBtns, BorderLayout.SOUTH);

        page.add(sumCard);
        page.add(aiCard);
        return page;
    }

    // =========================================================================
    // STATUS BAR
    // =========================================================================

    private JPanel buildStatusBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(BG_CANVAS);
        bar.setBorder(BorderFactory.createEmptyBorder(0, 24, 10, 24));

        JPanel inner = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        inner.setOpaque(false);
        inner.add(new ColorDot(GREEN, 7));
        statusLabel.setFont(FONT_SMALL);
        statusLabel.setForeground(TEXT_SECONDARY);
        inner.add(statusLabel);
        bar.add(inner, BorderLayout.WEST);

        JLabel hint = new JLabel("Auto-saves on exit · Pure Java 17");
        hint.setFont(new Font(SANS, Font.PLAIN, 11));
        hint.setForeground(TEXT_MUTED);
        hint.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 8));
        bar.add(hint, BorderLayout.EAST);
        return bar;
    }

    private void setStatus(String message) {
        statusLabel.setText(message);
    }

    // =========================================================================
    // BACKEND-DRIVEN REFRESH & ACTION HANDLERS (ALL CALLS VIA AppController)
    // =========================================================================

    /** Re-reads every number and every expense from the backend and updates all visuals. */
    private void refreshDashboard() {
        ExpenseManager m = app.getManager();
        double budget = m.getBudget();
        double spent = m.getTotalSpent();
        double remaining = m.getRemaining();
        double food = m.getTotalByCategory("FOOD");
        double transport = m.getTotalByCategory("TRANSPORT");
        double other = m.getTotalByCategory("OTHER");
        double waste = m.getFoodWasteTotal();
        int count = m.getCount();

        // Header week & budget field
        String wk = m.getWeekStart();
        weekBadgeLabel.setText(wk == null || wk.isEmpty() ? "Current Week" : "Week of " + wk);
        if (budget > 0) {
            budgetField.setText(ExpenseManager.twoDp(budget));
        }

        // KPI Cards
        budgetLabel.setText(ExpenseManager.money(budget));
        budgetSubLabel.setText(budget > 0 ? "Target set for this week" : "Set a weekly budget above");

        spentLabel.setText(ExpenseManager.money(spent));
        double usedRatio = budget > 0 ? Math.min(1.0, spent / budget) : 0.0;
        long usedPct = budget > 0 ? Math.round(spent / budget * 100.0) : 0;
        spentSubLabel.setText(budget > 0 ? usedPct + "% of budget used" : "No budget set yet");
        budgetMeter.setProgress(usedRatio, remaining < 0 ? RED : ACCENT);

        remainingLabel.setText(ExpenseManager.money(remaining));
        remainingLabel.setForeground(remaining < 0 ? RED : GREEN);
        remainingSubLabel.setText(count + (count == 1 ? " expense recorded" : " expenses recorded"));

        wasteLabel.setText(ExpenseManager.money(waste));
        wasteLabel.setForeground(waste > 0 ? RED : GREEN);
        long wastePct = food > 0 ? Math.round(waste / food * 100.0) : 0;
        wasteSubLabel.setText(food > 0 ? wastePct + "% of food spending" : "No food wasted yet");

        // Donut chart & category legend
        countPillLabel.setText(count + (count == 1 ? " expense" : " expenses"));
        donutPanel.setData(food, transport, other, spent);

        foodLegendAmt.setText(ExpenseManager.money(food));
        transportLegendAmt.setText(ExpenseManager.money(transport));
        otherLegendAmt.setText(ExpenseManager.money(other));

        double fRatio = spent > 0 ? food / spent : 0;
        double tRatio = spent > 0 ? transport / spent : 0;
        double oRatio = spent > 0 ? other / spent : 0;
        foodLegendPct.setText(Math.round(fRatio * 100) + "%");
        transportLegendPct.setText(Math.round(tRatio * 100) + "%");
        otherLegendPct.setText(Math.round(oRatio * 100) + "%");
        foodBar.setProgress(fRatio, CAT_FOOD);
        transportBar.setProgress(tRatio, CAT_TRANSPORT);
        otherBar.setProgress(oRatio, CAT_OTHER);

        if (waste > 0 && food > 0) {
            wasteCalloutLabel.setText("SDG 12 Alert: " + ExpenseManager.money(waste)
                    + " (" + wastePct + "% of food spend) was thrown away this week.");
            wasteCalloutLabel.setForeground(RED);
        } else {
            wasteCalloutLabel.setText("SDG 12 Status: Zero food waste recorded this week.");
            wasteCalloutLabel.setForeground(GREEN);
        }

        // Right Summary key-value table
        summaryVals[0].setText(String.valueOf(count));
        summaryVals[1].setText(ExpenseManager.money(food));
        summaryVals[2].setText(ExpenseManager.money(transport));
        summaryVals[3].setText(ExpenseManager.money(other));
        summaryVals[4].setText(ExpenseManager.money(spent));
        summaryVals[5].setText(ExpenseManager.money(remaining));
        summaryVals[5].setForeground(remaining < 0 ? RED : GREEN);
        summaryVals[6].setText(ExpenseManager.money(waste));
        summaryVals[6].setForeground(waste > 0 ? RED : GREEN);

        // Reports page summary text
        advisorSummaryArea.setText(app.getSummary());

        // Transactions table
        tableModel.setRowCount(0);
        Expense[] all = m.getAllExpenses();
        for (int i = 0; i < all.length; i++) {
            Expense e = all[i];
            tableModel.addRow(new Object[]{
                "#" + e.getId(),
                e.getCategory(),
                e.getDescription(),
                e.getDate(),
                e.isWasted() ? "Wasted" : "",
                ExpenseManager.money(e.getAmount())
            });
        }
    }

    /** "Set Budget" button. */
    private void onSetBudget() {
        try {
            app.setBudget(budgetField.getText());
            setStatus("Budget set to " + ExpenseManager.money(app.getManager().getBudget())
                    + " for the week starting " + app.getManager().getWeekStart() + ".");
            refreshDashboard();
        } catch (InvalidInputException ex) {
            showError("Input error", ex.getMessage());
        } catch (InvalidBudgetException ex) {
            showError("Budget error", ex.getMessage());
        }
    }

    /** "+ Add Expense" button. */
    private void onAddExpense() {
        try {
            Expense e = app.addExpense((String) categoryBox.getSelectedItem(),
                    descriptionField.getText(), amountField.getText(), wastedBox.isSelected());
            setStatus("Added: " + e);
            descriptionField.setText("");
            amountField.setText("");
            wastedBox.setSelected(false);
            refreshDashboard();
        } catch (InvalidInputException ex) {
            showError("Input error", ex.getMessage());
        } catch (InvalidAmountException ex) {
            showError("Amount error", ex.getMessage());
        }
    }

    /** "Delete Selected" button: deletes the row picked in the table. */
    private void onDeleteSelected() {
        int row = table.getSelectedRow();
        if (row == -1) {
            showError("Nothing selected", "Click an expense row in Transactions first.");
            return;
        }
        String rawId = tableModel.getValueAt(row, 0).toString();
        String id = rawId.startsWith("#") ? rawId.substring(1) : rawId;
        try {
            app.deleteExpense(id);
            setStatus("Deleted expense #" + id + ".");
            refreshDashboard();
        } catch (InvalidInputException ex) {
            showError("Input error", ex.getMessage());
        }
    }

    /** Updates the weekly summary display. */
    private void onShowSummary() {
        String sum = app.getSummary();
        advisorSummaryArea.setText(sum);
        setStatus("Weekly summary updated.");
    }

    /** Saves weekly summary report to summary.txt. */
    private void onSaveReport() {
        String msg = app.saveSummaryReport();
        setStatus(msg);
        JOptionPane.showMessageDialog(this, msg, "Summary Report", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * "Get AI Spending Tips" button. Runs on a background thread so the window never freezes.
     */
    private void onAiTips() {
        aiButton.setEnabled(false);
        advisorAiButton.setEnabled(false);
        String loading = "Asking the AI advisor... (this can take a few seconds)";
        outputArea.setText(loading);
        advisorTipsArea.setText(loading);
        setStatus("Contacting AI advisor...");

        new Thread(() -> {
            String tips = app.getSpendingTips();          // slow part, off the window thread
            SwingUtilities.invokeLater(() -> {           // back on the window thread
                outputArea.setText(tips);
                outputArea.setCaretPosition(0);
                advisorTipsArea.setText(tips);
                advisorTipsArea.setCaretPosition(0);
                aiButton.setEnabled(true);
                advisorAiButton.setEnabled(true);
                setStatus("Spending tips ready.");
            });
        }).start();
    }

    /** "Start New Week" action: archives summary, clears expenses, keeps budget. */
    private void onStartNewWeek() {
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Save this week's summary to summary.txt and clear all expenses for a new week?",
                "Start New Week",
                JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            setStatus(app.startNewWeek());
            refreshDashboard();
        }
    }

    /** Closing the window saves first, then exits. */
    private void onExit() {
        System.out.println(app.saveData());
        dispose();
        System.exit(0);
    }

    /** Shows a friendly warning box for caught custom exceptions. */
    private void showError(String title, String message) {
        JOptionPane.showMessageDialog(this, message, title, JOptionPane.WARNING_MESSAGE);
    }

    private void styleComboBox(JComboBox<String> box) {
        box.setFont(FONT_SMALL_BOLD);
        box.setForeground(TEXT_PRIMARY);
        box.setBackground(BG_SUBTLE);
        box.setBorder(BorderFactory.createLineBorder(BORDER_LIGHT, 1));
        box.setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton arrow = new JButton() {
                    @Override
                    protected void paintComponent(Graphics g) {
                        Graphics2D g2 = (Graphics2D) g.create();
                        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                        g2.setColor(BG_SUBTLE);
                        g2.fillRect(0, 0, getWidth(), getHeight());
                        int cx = getWidth() / 2;
                        int cy = getHeight() / 2;
                        g2.setColor(TEXT_SECONDARY);
                        g2.setStroke(new BasicStroke(1.6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                        g2.drawLine(cx - 4, cy - 2, cx, cy + 2);
                        g2.drawLine(cx, cy + 2, cx + 4, cy - 2);
                        g2.dispose();
                    }
                };
                arrow.setBorder(BorderFactory.createEmptyBorder());
                arrow.setContentAreaFilled(false);
                arrow.setFocusPainted(false);
                return arrow;
            }
        });
        box.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                                                          int index, boolean isSelected, boolean cellHasFocus) {
                JLabel l = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                l.setFont(FONT_SMALL_BOLD);
                l.setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));
                if (isSelected) {
                    l.setBackground(ACCENT_SOFT);
                    l.setForeground(ACCENT_HOVER);
                } else {
                    l.setBackground(BG_CARD);
                    l.setForeground(TEXT_PRIMARY);
                }
                return l;
            }
        });
    }

    private void styleScrollPane(JScrollPane scroll) {
        scroll.getVerticalScrollBar().setPreferredSize(new Dimension(7, 0));
        scroll.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = BORDER_LIGHT;
                this.trackColor = BG_CARD;
            }

            @Override
            protected JButton createDecreaseButton(int orientation) {
                return zeroButton();
            }

            @Override
            protected JButton createIncreaseButton(int orientation) {
                return zeroButton();
            }

            private JButton zeroButton() {
                JButton b = new JButton();
                b.setPreferredSize(new Dimension(0, 0));
                return b;
            }

            @Override
            protected void paintThumb(Graphics g, JComponent c, java.awt.Rectangle r) {
                if (r.isEmpty() || !scrollbar.isEnabled()) {
                    return;
                }
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(214, 208, 198));
                g2.fill(new RoundRectangle2D.Double(r.x + 1, r.y + 2, r.width - 2, r.height - 4, 6, 6));
                g2.dispose();
            }

            @Override
            protected void paintTrack(Graphics g, JComponent c, java.awt.Rectangle r) {
                g.setColor(BG_CARD);
                g.fillRect(r.x, r.y, r.width, r.height);
            }
        });
    }

    // =========================================================================
    // CUSTOM MODERN SWING RENDERERS & VECTOR COMPONENTS (PURE JAVA2D)
    // =========================================================================

    /** White/tinted rounded card with subtle 1px hairline border. */
    private static class RoundedCard extends JPanel {
        private final int radius;
        private final Color fill;
        private final Color stroke;

        RoundedCard(int radius, Color fill, Color stroke) {
            this.radius = radius;
            this.fill = fill;
            this.stroke = stroke;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth();
            int h = getHeight();
            // Subtle warm ambient shadow
            g2.setColor(new Color(28, 25, 20, 10));
            g2.fill(new RoundRectangle2D.Double(1, 2, w - 2, h - 2, radius, radius));
            // Card surface
            g2.setColor(fill);
            g2.fill(new RoundRectangle2D.Double(0, 0, w - 1, h - 2, radius, radius));
            // Hairline border
            g2.setColor(stroke);
            g2.setStroke(new BasicStroke(1f));
            g2.draw(new RoundRectangle2D.Double(0.5, 0.5, w - 2, h - 3, radius, radius));
            g2.dispose();
            super.paintComponent(g);
        }
    }

    /** Monarch-inspired geometric orange butterfly/ledger emblem painted in Graphics2D. */
    private static class BrandMark extends JComponent {
        BrandMark() {
            setPreferredSize(new Dimension(28, 28));
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(ACCENT_SOFT);
            g2.fill(new RoundRectangle2D.Double(0, 0, 28, 28, 8, 8));
            g2.setColor(ACCENT);
            g2.setStroke(new BasicStroke(2.2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            // Left & right symmetric wing arcs
            g2.draw(new RoundRectangle2D.Double(5, 6, 8, 10, 4, 4));
            g2.draw(new RoundRectangle2D.Double(15, 6, 8, 10, 4, 4));
            g2.draw(new RoundRectangle2D.Double(7, 15, 6, 7, 3, 3));
            g2.draw(new RoundRectangle2D.Double(15, 15, 6, 7, 3, 3));
            g2.dispose();
        }
    }

    /** Crisp anti-aliased colored dot for KPI headers and chart legend. */
    private static class ColorDot extends JComponent {
        private final Color color;
        private final int size;

        ColorDot(Color color, int size) {
            this.color = color;
            this.size = size;
            setPreferredSize(new Dimension(size, size));
            setMinimumSize(new Dimension(size, size));
            setMaximumSize(new Dimension(size, size));
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.fill(new Ellipse2D.Double(0, 0, size, size));
            g2.dispose();
        }
    }

    /** Slim rounded progress bar for budget utilization and category shares. */
    private static class ProgressMeter extends JComponent {
        private double progress = 0.0;
        private Color fill;

        ProgressMeter(Color fill) {
            this.fill = fill;
            setOpaque(false);
        }

        void setProgress(double p, Color c) {
            this.progress = Math.max(0.0, Math.min(1.0, p));
            this.fill = c;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth();
            int h = getHeight();
            g2.setColor(BORDER_DIVIDER);
            g2.fill(new RoundRectangle2D.Double(0, 0, w, h, h, h));
            int fw = (int) Math.round(w * progress);
            if (fw > 0) {
                g2.setColor(fill);
                g2.fill(new RoundRectangle2D.Double(0, 0, Math.max(h, fw), h, h, h));
            }
            g2.dispose();
        }
    }

    /** Smooth anti-aliased donut chart showing Food, Transport and Other spending. */
    private static class DonutChartPanel extends JPanel {
        private double food;
        private double transport;
        private double other;
        private double total;

        DonutChartPanel() {
            setOpaque(false);
        }

        void setData(double food, double transport, double other, double total) {
            this.food = food;
            this.transport = transport;
            this.other = other;
            this.total = total;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);

            int size = Math.min(getWidth(), getHeight()) - 22;
            int x = (getWidth() - size) / 2;
            int y = (getHeight() - size) / 2 + 2;
            float thickness = 18f;

            // Track ring
            g2.setStroke(new BasicStroke(thickness, BasicStroke.CAP_BUTT, BasicStroke.JOIN_ROUND));
            g2.setColor(BORDER_DIVIDER);
            g2.draw(new Arc2D.Double(x, y, size, size, 0, 360, Arc2D.OPEN));

            if (total > 0.001) {
                double[] vals = {food, transport, other};
                Color[] cols = {CAT_FOOD, CAT_TRANSPORT, CAT_OTHER};
                int nonZero = 0;
                for (int i = 0; i < vals.length; i++) {
                    if (vals[i] > 0.001) {
                        nonZero++;
                    }
                }
                double gap = nonZero > 1 ? 3.5 : 0.0;
                double start = 90.0;
                for (int i = 0; i < vals.length; i++) {
                    if (vals[i] <= 0.001) {
                        continue;
                    }
                    double sweep = (vals[i] / total) * 360.0;
                    double drawSweep = Math.max(2.0, sweep - gap);
                    g2.setColor(cols[i]);
                    g2.draw(new Arc2D.Double(x, y, size, size, start - gap / 2.0, -drawSweep, Arc2D.OPEN));
                    start -= sweep;
                }
            }

            // Center total text
            String amtText = ExpenseManager.money(total);
            String capText = "Total Spent";
            g2.setFont(new Font(SANS, Font.BOLD, 16));
            FontMetrics fmAmt = g2.getFontMetrics();
            int cx = getWidth() / 2;
            int cy = getHeight() / 2 + 2;
            g2.setColor(TEXT_PRIMARY);
            g2.drawString(amtText, cx - fmAmt.stringWidth(amtText) / 2, cy + 2);

            g2.setFont(new Font(SANS, Font.PLAIN, 11));
            FontMetrics fmCap = g2.getFontMetrics();
            g2.setColor(TEXT_MUTED);
            g2.drawString(capText, cx - fmCap.stringWidth(capText) / 2, cy + 18);

            g2.dispose();
        }
    }

    /** Modern pill button with PRIMARY (Monarch orange), SECONDARY, and DANGER styles. */
    private static class PillButton extends JButton {
        enum Style { PRIMARY, SECONDARY, DANGER }

        private final Style style;
        private boolean hovered = false;

        PillButton(String text, Style style) {
            super(text);
            this.style = style;
            setFont(FONT_SMALL_BOLD);
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setOpaque(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    hovered = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hovered = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);

            int w = getWidth();
            int h = getHeight();
            int r = 10;

            Color bg;
            Color fg;
            Color border = null;
            if (!isEnabled()) {
                bg = BORDER_LIGHT;
                fg = TEXT_MUTED;
            } else if (style == Style.PRIMARY) {
                bg = hovered ? ACCENT_HOVER : ACCENT;
                fg = Color.WHITE;
            } else if (style == Style.DANGER) {
                bg = hovered ? RED_BG : BG_CARD;
                fg = RED;
                border = new Color(252, 202, 202);
            } else {
                bg = hovered ? BG_SUBTLE : BG_CARD;
                fg = TEXT_PRIMARY;
                border = BORDER_LIGHT;
            }

            g2.setColor(bg);
            g2.fill(new RoundRectangle2D.Double(0, 0, w, h, r, r));
            if (border != null) {
                g2.setColor(border);
                g2.draw(new RoundRectangle2D.Double(0.5, 0.5, w - 1, h - 1, r, r));
            }

            g2.setFont(getFont());
            FontMetrics fm = g2.getFontMetrics();
            String txt = getText();
            int tx = (w - fm.stringWidth(txt)) / 2;
            int ty = (h - fm.getHeight()) / 2 + fm.getAscent();
            g2.setColor(fg);
            g2.drawString(txt, tx, ty);
            g2.dispose();
        }
    }

    /** Clean sidebar navigation pill button. */
    private static class NavButton extends JButton {
        private boolean active;
        private boolean hovered;

        NavButton(String text, boolean active) {
            super(text);
            this.active = active;
            setFont(FONT_BODY_BOLD);
            setHorizontalAlignment(SwingConstants.LEFT);
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setOpaque(false);
            setAlignmentX(Component.LEFT_ALIGNMENT);
            setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
            setPreferredSize(new Dimension(180, 36));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    hovered = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hovered = false;
                    repaint();
                }
            });
        }

        void setActive(boolean active) {
            this.active = active;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);

            int w = getWidth();
            int h = getHeight();
            if (active) {
                g2.setColor(ACCENT_SOFT);
                g2.fill(new RoundRectangle2D.Double(0, 0, w, h, 9, 9));
            } else if (hovered) {
                g2.setColor(BG_SUBTLE);
                g2.fill(new RoundRectangle2D.Double(0, 0, w, h, 9, 9));
            }

            if (active) {
                g2.setColor(ACCENT);
                g2.fill(new RoundRectangle2D.Double(0, 7, 3.5, h - 14, 4, 4));
            }

            g2.setFont(active ? FONT_BODY_BOLD : FONT_BODY);
            g2.setColor(active ? ACCENT_HOVER : TEXT_SECONDARY);
            FontMetrics fm = g2.getFontMetrics();
            int ty = (h - fm.getHeight()) / 2 + fm.getAscent();
            g2.drawString(getText(), 14, ty);
            g2.dispose();
        }
    }

    /** Segmented tab toggle button for the right insights card. */
    private static class TabButton extends JButton {
        private boolean active;

        TabButton(String text, boolean active) {
            super(text);
            this.active = active;
            setFont(FONT_SMALL_BOLD);
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setOpaque(false);
            setPreferredSize(new Dimension(0, 28));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        }

        void setActive(boolean active) {
            this.active = active;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);
            int w = getWidth();
            int h = getHeight();
            if (active) {
                g2.setColor(BG_CARD);
                g2.fill(new RoundRectangle2D.Double(0, 0, w, h, 8, 8));
                g2.setColor(BORDER_LIGHT);
                g2.draw(new RoundRectangle2D.Double(0.5, 0.5, w - 1, h - 1, 8, 8));
            }
            g2.setFont(FONT_SMALL_BOLD);
            g2.setColor(active ? TEXT_PRIMARY : TEXT_SECONDARY);
            FontMetrics fm = g2.getFontMetrics();
            String t = getText();
            g2.drawString(t, (w - fm.stringWidth(t)) / 2, (h - fm.getHeight()) / 2 + fm.getAscent());
            g2.dispose();
        }
    }

    /** Rounded text field with placeholder hint and Monarch orange focus border. */
    private static class RoundedTextField extends JTextField {
        private final String placeholder;
        private boolean focused = false;

        RoundedTextField(String placeholder, int cols) {
            super(cols);
            this.placeholder = placeholder;
            setOpaque(false);
            setFont(FONT_BODY);
            setForeground(TEXT_PRIMARY);
            setCaretColor(ACCENT);
            setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));
            addFocusListener(new FocusAdapter() {
                @Override
                public void focusGained(FocusEvent e) {
                    focused = true;
                    repaint();
                }

                @Override
                public void focusLost(FocusEvent e) {
                    focused = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth();
            int h = getHeight();
            g2.setColor(focused ? BG_CARD : BG_SUBTLE);
            g2.fill(new RoundRectangle2D.Double(0, 0, w, h, 9, 9));
            g2.setColor(focused ? ACCENT : BORDER_LIGHT);
            g2.setStroke(new BasicStroke(focused ? 1.5f : 1f));
            g2.draw(new RoundRectangle2D.Double(0.5, 0.5, w - 1, h - 1, 9, 9));
            g2.dispose();

            super.paintComponent(g);

            if (getText().isEmpty() && placeholder != null && !placeholder.isEmpty()) {
                Graphics2D g3 = (Graphics2D) g.create();
                g3.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);
                g3.setColor(TEXT_MUTED);
                g3.setFont(FONT_SMALL);
                FontMetrics fm = g3.getFontMetrics();
                g3.drawString(placeholder, 11, (h - fm.getHeight()) / 2 + fm.getAscent());
                g3.dispose();
            }
        }
    }

    /** Clean padded text renderer for non-badge table cells. */
    private static class CleanTextRenderer extends DefaultTableCellRenderer {
        private final Color color;
        private final Font font;
        private final int align;

        CleanTextRenderer(Color color, Font font, int align) {
            this.color = color;
            this.font = font;
            this.align = align;
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus, int row, int column) {
            JLabel l = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, false, row, column);
            l.setForeground(color);
            l.setFont(font);
            l.setHorizontalAlignment(align);
            l.setBackground(isSelected ? ACCENT_SOFT : BG_CARD);
            l.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
            return l;
        }
    }

    /** Paints FOOD / TRANSPORT / OTHER as rounded colored pill badges. */
    private static class CategoryPillRenderer extends DefaultTableCellRenderer {
        private Color pillBg = BG_SUBTLE;
        private Color pillFg = TEXT_PRIMARY;
        private String badgeText = "";
        private boolean rowSelected = false;

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus, int row, int column) {
            rowSelected = isSelected;
            badgeText = value == null ? "" : value.toString();
            if ("FOOD".equals(badgeText)) {
                pillBg = CAT_FOOD_BG;
                pillFg = CAT_FOOD_TXT;
            } else if ("TRANSPORT".equals(badgeText)) {
                pillBg = CAT_TRANSPORT_BG;
                pillFg = CAT_TRANSPORT_TXT;
            } else {
                pillBg = CAT_OTHER_BG;
                pillFg = CAT_OTHER_TXT;
            }
            setText("");
            setOpaque(true);
            setBackground(isSelected ? ACCENT_SOFT : BG_CARD);
            return this;
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);
            g2.setColor(rowSelected ? ACCENT_SOFT : BG_CARD);
            g2.fillRect(0, 0, getWidth(), getHeight());

            g2.setFont(new Font(SANS, Font.BOLD, 11));
            FontMetrics fm = g2.getFontMetrics();
            int pw = fm.stringWidth(badgeText) + 16;
            int ph = 22;
            int px = 8;
            int py = (getHeight() - ph) / 2;

            g2.setColor(pillBg);
            g2.fill(new RoundRectangle2D.Double(px, py, pw, ph, ph, ph));
            g2.setColor(pillFg);
            g2.drawString(badgeText, px + 8, py + (ph - fm.getHeight()) / 2 + fm.getAscent());
            g2.dispose();
        }
    }

    /** Paints "Wasted" as a crisp crimson pill badge or subtle dash when not wasted. */
    private static class WastedPillRenderer extends DefaultTableCellRenderer {
        private boolean wasted = false;
        private boolean rowSelected = false;

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus, int row, int column) {
            rowSelected = isSelected;
            wasted = value != null && !value.toString().isEmpty();
            setText("");
            setOpaque(true);
            setBackground(isSelected ? ACCENT_SOFT : BG_CARD);
            return this;
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);
            g2.setColor(rowSelected ? ACCENT_SOFT : BG_CARD);
            g2.fillRect(0, 0, getWidth(), getHeight());

            if (wasted) {
                String txt = "Wasted";
                g2.setFont(new Font(SANS, Font.BOLD, 11));
                FontMetrics fm = g2.getFontMetrics();
                int pw = fm.stringWidth(txt) + 14;
                int ph = 22;
                int px = 8;
                int py = (getHeight() - ph) / 2;
                g2.setColor(RED_BG);
                g2.fill(new RoundRectangle2D.Double(px, py, pw, ph, ph, ph));
                g2.setColor(RED);
                g2.drawString(txt, px + 7, py + (ph - fm.getHeight()) / 2 + fm.getAscent());
            } else {
                g2.setFont(FONT_SMALL);
                g2.setColor(BORDER_LIGHT);
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString("—", 14, (getHeight() - fm.getHeight()) / 2 + fm.getAscent());
            }
            g2.dispose();
        }
    }
}
