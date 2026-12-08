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
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.RoundRectangle2D;
import java.io.File;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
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
 * BajetKampusGUI - clean Apple-inspired desktop interface built in pure Java 17 Swing.
 * Owner: P4 (Testing, Demo & Pitch)
 *
 * Uses Apple's SF Pro Display typography (loaded dynamically with clean cross-platform fallback),
 * Apple HIG color tokens, vector Graphics2D icons, an iOS-style toggle switch, a rounded-cap
 * spending ring, and Apple Wallet-style transaction rows.
 *
 * Strictly follows every FOP rule:
 * - Zero Java Collections (no java.util.* imports) and zero external libraries.
 * - All business logic, validation, calculations, file I/O and AI calls go through AppController.
 */
public class BajetKampusGUI extends JFrame {

    // ===== APPLE HIG LIGHT MODE PALETTE =====
    private static final Color BG_CANVAS = new Color(245, 245, 247);       // #F5F5F7 Apple canvas
    private static final Color BG_SIDEBAR = new Color(251, 251, 253);      // #FBFBFD translucent-feel sidebar
    private static final Color BG_CARD = new Color(255, 255, 255);         // #FFFFFF elevated surface
    private static final Color BG_FILL = new Color(242, 242, 247);         // #F2F2F7 Apple secondarySystemFill
    private static final Color BG_HOVER = new Color(247, 247, 250);        // #F7F7FA subtle row hover
    private static final Color BORDER_HAIR = new Color(232, 232, 237);     // #E8E8ED crisp hairline
    private static final Color SEPARATOR = new Color(238, 238, 242);       // #EEEEF2 row divider

    private static final Color APPLE_BLUE = new Color(0, 122, 255);        // #007AFF systemBlue
    private static final Color APPLE_BLUE_HOVER = new Color(0, 102, 222);  // #0066DE
    private static final Color APPLE_BLUE_SOFT = new Color(234, 243, 255); // #EAF3FF

    private static final Color TEXT_PRIMARY = new Color(29, 29, 31);       // #1D1D1F Apple label
    private static final Color TEXT_SECONDARY = new Color(110, 110, 115);  // #6E6E73 secondaryLabel
    private static final Color TEXT_TERTIARY = new Color(134, 134, 139);   // #86868B tertiaryLabel

    // Apple Card / Wallet category palette
    private static final Color CAT_FOOD = new Color(255, 149, 0);          // #FF9500 systemOrange
    private static final Color CAT_FOOD_BG = new Color(255, 244, 229);
    private static final Color CAT_FOOD_TXT = new Color(196, 102, 0);

    private static final Color CAT_TRANSPORT = new Color(0, 122, 255);     // #007AFF systemBlue
    private static final Color CAT_TRANSPORT_BG = new Color(234, 243, 255);
    private static final Color CAT_TRANSPORT_TXT = new Color(0, 94, 203);

    private static final Color CAT_OTHER = new Color(175, 82, 222);        // #AF52DE systemPurple
    private static final Color CAT_OTHER_BG = new Color(246, 236, 252);
    private static final Color CAT_OTHER_TXT = new Color(137, 52, 184);

    private static final Color APPLE_GREEN = new Color(40, 167, 69);       // refined systemGreen
    private static final Color APPLE_GREEN_BG = new Color(234, 249, 238);
    private static final Color APPLE_RED = new Color(255, 59, 48);         // #FF3B30 systemRed
    private static final Color APPLE_RED_BG = new Color(255, 235, 234);
    private static final Color APPLE_INDIGO = new Color(88, 86, 214);      // #5856D6 systemIndigo
    private static final Color APPLE_PINK = new Color(255, 45, 85);        // #FF2D55 systemPink

    // ===== APPLE SF PRO DISPLAY TYPOGRAPHY =====
    private static final Font SF_REGULAR_BASE = loadAppleBaseFont("SFPRODISPLAYREGULAR.OTF", Font.PLAIN);
    private static final Font SF_MEDIUM_BASE = loadAppleBaseFont("SFPRODISPLAYMEDIUM.OTF", Font.PLAIN);
    private static final Font SF_BOLD_BASE = loadAppleBaseFont("SFPRODISPLAYBOLD.OTF", Font.BOLD);

    private static final Font FONT_BRAND = sfBold(17f);
    private static final Font FONT_PAGE_TITLE = sfBold(26f);
    private static final Font FONT_CARD_TITLE = sfBold(15f);
    private static final Font FONT_KPI_VALUE = sfBold(23f);
    private static final Font FONT_MICRO = sfMedium(11f);
    private static final Font FONT_BODY = sfRegular(13.5f);
    private static final Font FONT_BODY_MED = sfMedium(13.5f);
    private static final Font FONT_BODY_BOLD = sfBold(13.5f);
    private static final Font FONT_SMALL = sfRegular(12f);
    private static final Font FONT_SMALL_MED = sfMedium(12f);
    private static final Font FONT_SMALL_BOLD = sfBold(12f);
    private static final Font FONT_CAPTION = sfRegular(11f);

    private static final String CARD_OVERVIEW = "OVERVIEW";
    private static final String CARD_ADVISOR = "ADVISOR";

    // ===== BACKEND CONTROLLER =====
    private AppController app;
    private String activeCategoryFilter = "ALL";
    private int hoveredTableRow = -1;

    // ===== HEADER & NAVIGATION =====
    private JLabel pageTitleLabel = new JLabel("Overview");
    private JLabel weekBadgeLabel = new JLabel();
    private AppleTextField budgetField = new AppleTextField("100.00", 6);
    private SidebarButton navOverviewBtn;
    private SidebarButton navAdvisorBtn;
    private CardLayout mainCards = new CardLayout();
    private JPanel mainCardPanel = new JPanel(mainCards);

    // ===== KPI WIDGET TILES =====
    private JLabel budgetLabel = new JLabel("RM0.00");
    private JLabel budgetSubLabel = new JLabel("Weekly target");
    private JLabel spentLabel = new JLabel("RM0.00");
    private JLabel spentSubLabel = new JLabel("0% of budget used");
    private JLabel remainingLabel = new JLabel("RM0.00");
    private JLabel remainingSubLabel = new JLabel("0 expenses");
    private JLabel wasteLabel = new JLabel("RM0.00");
    private JLabel wasteSubLabel = new JLabel("0% of food spend");
    private CapsuleMeter budgetMeter = new CapsuleMeter(APPLE_BLUE);

    // ===== SPENDING RING & CATEGORY BREAKDOWN =====
    private SpendingRingPanel ringPanel = new SpendingRingPanel();
    private JLabel foodLegendAmt = new JLabel("RM0.00");
    private JLabel foodLegendPct = new JLabel("0%");
    private CapsuleMeter foodBar = new CapsuleMeter(CAT_FOOD);
    private JLabel transportLegendAmt = new JLabel("RM0.00");
    private JLabel transportLegendPct = new JLabel("0%");
    private CapsuleMeter transportBar = new CapsuleMeter(CAT_TRANSPORT);
    private JLabel otherLegendAmt = new JLabel("RM0.00");
    private JLabel otherLegendPct = new JLabel("0%");
    private CapsuleMeter otherBar = new CapsuleMeter(CAT_OTHER);
    private JLabel wasteBannerLabel = new JLabel();
    private RoundedSurface wasteBannerCard;

    // ===== SPOTLIGHT-STYLE QUICK-ADD BAR =====
    private JComboBox<String> categoryBox = new JComboBox<>(Expense.CATEGORIES);
    private AppleTextField descriptionField = new AppleTextField("Add an expense, e.g. Nasi lemak", 16);
    private AppleTextField amountField = new AppleTextField("4.50", 5);
    private AppleToggleSwitch wastedSwitch = new AppleToggleSwitch();
    private JLabel wastedLabel = new JLabel("Wasted");

    // ===== TRANSACTIONS TABLE & FILTER PILLS =====
    private FilterPillButton[] filterBtns = new FilterPillButton[4];
    private DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "EXPENSE", "CATEGORY", "DATE", "STATUS", "AMOUNT"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private JTable table = new JTable(tableModel);

    // ===== RIGHT INSIGHTS CARD (SUMMARY / AI TIPS) =====
    private CardLayout rightCards = new CardLayout();
    private JPanel rightCardContent = new JPanel(rightCards);
    private SegmentedButton tabSummaryBtn;
    private SegmentedButton tabAiBtn;
    private JLabel[] summaryVals = new JLabel[7];
    private JTextArea outputArea = new JTextArea();
    private JTextArea advisorSummaryArea = new JTextArea();
    private JTextArea advisorTipsArea = new JTextArea();
    private AppleButton aiButton;
    private AppleButton advisorAiButton;
    private JLabel statusLabel = new JLabel("Ready");

    /** Loads Apple SF Pro Display from local/system fonts with clean fallback. */
    private static Font loadAppleBaseFont(String fileName, int fallbackStyle) {
        String localApp = System.getenv("LOCALAPPDATA");
        String[] candidates = {
            localApp != null ? localApp + "/Microsoft/Windows/Fonts/" + fileName : "",
            "C:/Windows/Fonts/" + fileName,
            "/System/Library/Fonts/SFNS.ttf",
            "/Library/Fonts/" + fileName
        };
        for (int i = 0; i < candidates.length; i++) {
            if (candidates[i].isEmpty()) {
                continue;
            }
            File f = new File(candidates[i]);
            if (f.exists()) {
                try {
                    return Font.createFont(Font.TRUETYPE_FONT, f);
                } catch (Exception ex) {
                    // fall through to system font
                }
            }
        }
        String os = System.getProperty("os.name", "").toLowerCase();
        String fallbackName = os.contains("mac") ? "Helvetica Neue" : "Segoe UI";
        return new Font(fallbackName, fallbackStyle, 13);
    }

    private static Font sfRegular(float size) {
        return SF_REGULAR_BASE.deriveFont(size);
    }

    private static Font sfMedium(float size) {
        return SF_MEDIUM_BASE.deriveFont(size);
    }

    private static Font sfBold(float size) {
        return SF_BOLD_BASE.deriveFont(size);
    }

    /** Builds the window, shows the loaded data, and saves when the window closes. */
    public BajetKampusGUI(AppController app) {
        super("BajetKampus");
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
        setMinimumSize(new Dimension(1140, 760));
        setPreferredSize(new Dimension(1280, 850));
        pack();
        setLocationRelativeTo(null);
    }

    private void configureGlobalLook() {
        UIManager.put("OptionPane.background", BG_CARD);
        UIManager.put("Panel.background", BG_CARD);
        UIManager.put("OptionPane.messageFont", FONT_BODY);
        UIManager.put("OptionPane.buttonFont", FONT_SMALL_MED);
    }

    /** Builds the sidebar, top bar, overview dashboard, reports/AI view, and status strip. */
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
    // SIDEBAR (macOS Sequoia Finder/Wallet style)
    // =========================================================================

    private JPanel buildSidebar() {
        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setPreferredSize(new Dimension(232, 0));
        sidebar.setBackground(BG_SIDEBAR);
        sidebar.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, BORDER_HAIR));

        // App icon + wordmark
        JPanel brandPanel = new JPanel(new BorderLayout(11, 0));
        brandPanel.setOpaque(false);
        brandPanel.setBorder(BorderFactory.createEmptyBorder(22, 18, 22, 14));
        JPanel iconWrap = new JPanel(new GridBagLayout());
        iconWrap.setOpaque(false);
        iconWrap.add(new AppIconMark());
        brandPanel.add(iconWrap, BorderLayout.WEST);

        JPanel brandText = new JPanel();
        brandText.setLayout(new BoxLayout(brandText, BoxLayout.Y_AXIS));
        brandText.setOpaque(false);
        JLabel title = new JLabel("BajetKampus");
        title.setFont(FONT_BRAND);
        title.setForeground(TEXT_PRIMARY);
        JLabel sub = new JLabel("Student Finance · SDG 12");
        sub.setFont(FONT_CAPTION);
        sub.setForeground(TEXT_TERTIARY);
        sub.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 8));
        brandText.add(title);
        brandText.add(Box.createVerticalStrut(1));
        brandText.add(sub);
        brandPanel.add(brandText, BorderLayout.CENTER);
        sidebar.add(brandPanel, BorderLayout.NORTH);

        // Navigation section
        JPanel navList = new JPanel();
        navList.setLayout(new BoxLayout(navList, BoxLayout.Y_AXIS));
        navList.setOpaque(false);
        navList.setBorder(BorderFactory.createEmptyBorder(2, 12, 12, 12));

        navList.add(makeSidebarSectionLabel("MENU"));
        navOverviewBtn = new SidebarButton("Overview", SidebarButton.IconType.GRID, true);
        navAdvisorBtn = new SidebarButton("Reports & AI", SidebarButton.IconType.SPARKLE, false);

        navOverviewBtn.addActionListener(e -> switchMainView(CARD_OVERVIEW));
        navAdvisorBtn.addActionListener(e -> {
            onShowSummary();
            switchMainView(CARD_ADVISOR);
        });

        navList.add(navOverviewBtn);
        navList.add(Box.createVerticalStrut(4));
        navList.add(navAdvisorBtn);

        navList.add(Box.createVerticalStrut(24));
        navList.add(makeSidebarSectionLabel("ACTIONS"));

        SidebarButton saveBtn = new SidebarButton("Save Data", SidebarButton.IconType.SAVE, false);
        saveBtn.addActionListener(e -> setStatus(app.saveData()));
        SidebarButton exportBtn = new SidebarButton("Export Summary", SidebarButton.IconType.DOC, false);
        exportBtn.addActionListener(e -> onSaveReport());
        SidebarButton newWeekBtn = new SidebarButton("Start New Week", SidebarButton.IconType.REFRESH, false);
        newWeekBtn.addActionListener(e -> onStartNewWeek());

        navList.add(saveBtn);
        navList.add(Box.createVerticalStrut(4));
        navList.add(exportBtn);
        navList.add(Box.createVerticalStrut(4));
        navList.add(newWeekBtn);
        navList.add(Box.createVerticalGlue());

        sidebar.add(navList, BorderLayout.CENTER);

        // Bottom info card
        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.setBorder(BorderFactory.createEmptyBorder(12, 14, 18, 14));
        RoundedSurface chip = new RoundedSurface(14, BG_FILL, BORDER_HAIR, false);
        chip.setLayout(new BoxLayout(chip, BoxLayout.Y_AXIS));
        chip.setBorder(BorderFactory.createEmptyBorder(11, 13, 11, 13));
        JLabel t1 = new JLabel("Track 8 · Fintech");
        t1.setFont(FONT_SMALL_BOLD);
        t1.setForeground(TEXT_PRIMARY);
        JLabel t2 = new JLabel("Team Jom Kira · Group 9");
        t2.setFont(FONT_CAPTION);
        t2.setForeground(TEXT_SECONDARY);
        t2.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 8));
        chip.add(t1);
        chip.add(Box.createVerticalStrut(2));
        chip.add(t2);
        footer.add(chip, BorderLayout.CENTER);
        sidebar.add(footer, BorderLayout.SOUTH);

        return sidebar;
    }

    private JLabel makeSidebarSectionLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(sfBold(10f));
        l.setForeground(TEXT_TERTIARY);
        l.setBorder(BorderFactory.createEmptyBorder(0, 12, 8, 0));
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        return l;
    }

    private void switchMainView(String card) {
        mainCards.show(mainCardPanel, card);
        boolean isOverview = CARD_OVERVIEW.equals(card);
        navOverviewBtn.setActive(isOverview);
        navAdvisorBtn.setActive(!isOverview);
        pageTitleLabel.setText(isOverview ? "Overview" : "Reports & AI Advisor");
    }

    // =========================================================================
    // TOP HEADER BAR
    // =========================================================================

    private JPanel buildHeaderBar() {
        JPanel header = new JPanel(new BorderLayout(16, 0));
        header.setBackground(BG_CANVAS);
        header.setBorder(BorderFactory.createEmptyBorder(18, 26, 12, 26));

        // Left: Large Apple title + subtle week capsule
        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        left.setOpaque(false);
        pageTitleLabel.setFont(FONT_PAGE_TITLE);
        pageTitleLabel.setForeground(TEXT_PRIMARY);
        left.add(pageTitleLabel);

        weekBadgeLabel.setFont(FONT_SMALL_MED);
        weekBadgeLabel.setForeground(TEXT_SECONDARY);
        RoundedSurface weekPill = new RoundedSurface(16, BG_CARD, BORDER_HAIR, false);
        weekPill.setLayout(new FlowLayout(FlowLayout.CENTER, 12, 5));
        weekPill.add(weekBadgeLabel);
        left.add(weekPill);
        header.add(left, BorderLayout.WEST);

        // Right: Inline Apple-style budget capsule
        RoundedSurface budgetPill = new RoundedSurface(18, BG_CARD, BORDER_HAIR, true);
        budgetPill.setLayout(new FlowLayout(FlowLayout.LEFT, 8, 5));
        budgetPill.setBorder(BorderFactory.createEmptyBorder(1, 12, 1, 6));

        JLabel bLbl = new JLabel("Weekly Budget");
        bLbl.setFont(FONT_SMALL_MED);
        bLbl.setForeground(TEXT_SECONDARY);
        budgetPill.add(bLbl);

        JLabel rmLbl = new JLabel("RM");
        rmLbl.setFont(FONT_SMALL_BOLD);
        rmLbl.setForeground(TEXT_TERTIARY);
        budgetPill.add(rmLbl);

        budgetField.setPreferredSize(new Dimension(78, 30));
        budgetField.addActionListener(e -> onSetBudget());
        budgetPill.add(budgetField);

        AppleButton setBudgetBtn = new AppleButton("Update", AppleButton.Style.PRIMARY);
        setBudgetBtn.setPreferredSize(new Dimension(76, 30));
        setBudgetBtn.addActionListener(e -> onSetBudget());
        budgetPill.add(setBudgetBtn);

        header.add(budgetPill, BorderLayout.EAST);
        return header;
    }

    // =========================================================================
    // OVERVIEW PAGE (HERO RING + 2x2 APPLE WIDGETS + QUICK-ADD + WALLET TABLE)
    // =========================================================================

    private JPanel buildOverviewPage() {
        JPanel page = new JPanel(new BorderLayout(0, 14));
        page.setOpaque(false);
        page.setBorder(BorderFactory.createEmptyBorder(0, 26, 12, 26));

        JPanel topStack = new JPanel();
        topStack.setLayout(new BoxLayout(topStack, BoxLayout.Y_AXIS));
        topStack.setOpaque(false);

        // Hero Row: Left Spending Ring Card (~55%) + Right 2x2 KPI Apple Widgets (~45%)
        JPanel heroRow = new JPanel(new GridBagLayout());
        heroRow.setOpaque(false);
        heroRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        heroRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 232));

        GridBagConstraints hg = new GridBagConstraints();
        hg.fill = GridBagConstraints.BOTH;
        hg.gridy = 0;
        hg.weighty = 1.0;

        hg.gridx = 0;
        hg.weightx = 0.56;
        hg.insets = new Insets(0, 0, 0, 14);
        heroRow.add(buildSpendingRingCard(), hg);

        hg.gridx = 1;
        hg.weightx = 0.44;
        hg.insets = new Insets(0, 0, 0, 0);
        heroRow.add(buildKpiWidgetGrid(), hg);

        topStack.add(heroRow);
        topStack.add(Box.createVerticalStrut(14));

        // Spotlight-style Quick Add Expense Pill Bar
        JPanel addBar = buildQuickAddBar();
        addBar.setAlignmentX(Component.LEFT_ALIGNMENT);
        topStack.add(addBar);

        page.add(topStack, BorderLayout.NORTH);

        // Bottom Split: Apple Wallet Transactions (63%) + Summary / AI Tips Card (37%)
        JPanel bottomGrid = new JPanel(new GridBagLayout());
        bottomGrid.setOpaque(false);
        GridBagConstraints bg = new GridBagConstraints();
        bg.fill = GridBagConstraints.BOTH;
        bg.gridy = 0;
        bg.weighty = 1.0;

        bg.gridx = 0;
        bg.weightx = 0.63;
        bg.insets = new Insets(0, 0, 0, 14);
        bottomGrid.add(buildTransactionsCard(), bg);

        bg.gridx = 1;
        bg.weightx = 0.37;
        bg.insets = new Insets(0, 0, 0, 0);
        bottomGrid.add(buildRightInsightsCard(), bg);

        page.add(bottomGrid, BorderLayout.CENTER);
        return page;
    }

    private RoundedSurface buildSpendingRingCard() {
        RoundedSurface card = new RoundedSurface(20, BG_CARD, BORDER_HAIR, true);
        card.setLayout(new BorderLayout(16, 10));
        card.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        // Card header
        JPanel head = new JPanel(new BorderLayout());
        head.setOpaque(false);
        JLabel title = new JLabel("Spending Breakdown");
        title.setFont(FONT_CARD_TITLE);
        title.setForeground(TEXT_PRIMARY);
        JLabel sub = new JLabel("Categories");
        sub.setFont(FONT_SMALL_MED);
        sub.setForeground(TEXT_TERTIARY);
        head.add(title, BorderLayout.WEST);
        head.add(sub, BorderLayout.EAST);
        card.add(head, BorderLayout.NORTH);

        // Left: Apple Card-style rounded-cap ring
        ringPanel.setPreferredSize(new Dimension(156, 142));
        card.add(ringPanel, BorderLayout.WEST);

        // Center: Category rows + SDG 12 callout pill
        JPanel right = new JPanel();
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));
        right.setOpaque(false);
        right.setBorder(BorderFactory.createEmptyBorder(4, 4, 0, 0));

        right.add(makeCategoryBreakdownRow("Food", CAT_FOOD, foodLegendAmt, foodLegendPct, foodBar));
        right.add(Box.createVerticalStrut(10));
        right.add(makeCategoryBreakdownRow("Transport", CAT_TRANSPORT, transportLegendAmt, transportLegendPct, transportBar));
        right.add(Box.createVerticalStrut(10));
        right.add(makeCategoryBreakdownRow("Other", CAT_OTHER, otherLegendAmt, otherLegendPct, otherBar));
        right.add(Box.createVerticalStrut(12));

        wasteBannerCard = new RoundedSurface(10, APPLE_RED_BG, new Color(255, 214, 212), false);
        wasteBannerCard.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 5));
        wasteBannerCard.setAlignmentX(Component.LEFT_ALIGNMENT);
        wasteBannerCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        wasteBannerLabel.setFont(FONT_SMALL_MED);
        wasteBannerLabel.setForeground(APPLE_RED);
        wasteBannerCard.add(wasteBannerLabel);
        right.add(wasteBannerCard);

        card.add(right, BorderLayout.CENTER);
        return card;
    }

    private JPanel makeCategoryBreakdownRow(String name, Color color, JLabel amtLbl,
                                            JLabel pctLbl, CapsuleMeter bar) {
        JPanel row = new JPanel(new BorderLayout(10, 0));
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 26));

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 3));
        left.setOpaque(false);
        left.setPreferredSize(new Dimension(102, 24));
        left.add(new ColorDot(color, 9));
        JLabel n = new JLabel(name);
        n.setFont(FONT_BODY_MED);
        n.setForeground(TEXT_PRIMARY);
        left.add(n);
        row.add(left, BorderLayout.WEST);

        JPanel mid = new JPanel(new BorderLayout());
        mid.setOpaque(false);
        mid.setBorder(BorderFactory.createEmptyBorder(9, 0, 9, 0));
        bar.setPreferredSize(new Dimension(80, 7));
        mid.add(bar, BorderLayout.CENTER);
        row.add(mid, BorderLayout.CENTER);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 3));
        right.setOpaque(false);
        right.setPreferredSize(new Dimension(112, 24));
        amtLbl.setFont(FONT_BODY_BOLD);
        amtLbl.setForeground(TEXT_PRIMARY);
        pctLbl.setFont(FONT_SMALL);
        pctLbl.setForeground(TEXT_TERTIARY);
        right.add(amtLbl);
        right.add(pctLbl);
        row.add(right, BorderLayout.EAST);

        return row;
    }

    private JPanel buildKpiWidgetGrid() {
        JPanel grid = new JPanel(new GridLayout(2, 2, 12, 12));
        grid.setOpaque(false);
        grid.add(makeAppleWidget("Budget", budgetLabel, budgetSubLabel, APPLE_BLUE, APPLE_BLUE_SOFT, WidgetBadge.Kind.WALLET, null));
        grid.add(makeAppleWidget("Total Spent", spentLabel, spentSubLabel, CAT_FOOD, CAT_FOOD_BG, WidgetBadge.Kind.CHART, budgetMeter));
        grid.add(makeAppleWidget("Remaining", remainingLabel, remainingSubLabel, APPLE_GREEN, APPLE_GREEN_BG, WidgetBadge.Kind.CHECK, null));
        grid.add(makeAppleWidget("Food Wasted", wasteLabel, wasteSubLabel, APPLE_RED, APPLE_RED_BG, WidgetBadge.Kind.LEAF, null));
        return grid;
    }

    private RoundedSurface makeAppleWidget(String title, JLabel valLbl, JLabel subLbl,
                                           Color fg, Color badgeBg, WidgetBadge.Kind iconKind,
                                           CapsuleMeter meter) {
        RoundedSurface card = new RoundedSurface(18, BG_CARD, BORDER_HAIR, true);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));

        JPanel head = new JPanel(new BorderLayout());
        head.setOpaque(false);
        head.setAlignmentX(Component.LEFT_ALIGNMENT);
        head.setMaximumSize(new Dimension(Integer.MAX_VALUE, 24));
        JLabel t = new JLabel(title);
        t.setFont(FONT_SMALL_MED);
        t.setForeground(TEXT_SECONDARY);
        t.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 8));
        head.add(t, BorderLayout.WEST);
        head.add(new WidgetBadge(badgeBg, fg, iconKind), BorderLayout.EAST);

        valLbl.setFont(FONT_KPI_VALUE);
        valLbl.setForeground(TEXT_PRIMARY);
        valLbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        valLbl.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 6));

        subLbl.setFont(FONT_CAPTION);
        subLbl.setForeground(TEXT_TERTIARY);
        subLbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        subLbl.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 8));

        card.add(head);
        card.add(Box.createVerticalStrut(6));
        card.add(valLbl);
        card.add(Box.createVerticalStrut(4));
        if (meter != null) {
            meter.setAlignmentX(Component.LEFT_ALIGNMENT);
            meter.setPreferredSize(new Dimension(80, 5));
            meter.setMaximumSize(new Dimension(Integer.MAX_VALUE, 5));
            card.add(meter);
            card.add(Box.createVerticalStrut(4));
        }
        card.add(subLbl);
        return card;
    }

    private RoundedSurface buildQuickAddBar() {
        RoundedSurface bar = new RoundedSurface(18, BG_CARD, BORDER_HAIR, true);
        bar.setLayout(new BorderLayout(12, 0));
        bar.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));
        bar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 58));

        JPanel fields = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        fields.setOpaque(false);

        styleComboBox(categoryBox);
        categoryBox.setPreferredSize(new Dimension(136, 36));
        fields.add(categoryBox);

        descriptionField.setPreferredSize(new Dimension(245, 36));
        descriptionField.addActionListener(e -> onAddExpense());
        fields.add(descriptionField);

        JLabel rm = new JLabel("RM");
        rm.setFont(FONT_SMALL_BOLD);
        rm.setForeground(TEXT_TERTIARY);
        fields.add(rm);

        amountField.setPreferredSize(new Dimension(82, 36));
        amountField.addActionListener(e -> onAddExpense());
        fields.add(amountField);

        // Apple iOS Sliding Toggle Switch for SDG 12 Food Waste
        JPanel toggleWrap = new JPanel(new FlowLayout(FlowLayout.LEFT, 7, 4));
        toggleWrap.setOpaque(false);
        toggleWrap.add(wastedSwitch);
        wastedLabel.setFont(FONT_SMALL_MED);
        wastedLabel.setForeground(TEXT_SECONDARY);
        wastedLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        wastedLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (wastedSwitch.isEnabled()) {
                    wastedSwitch.setSelected(!wastedSwitch.isSelected());
                }
            }
        });
        toggleWrap.add(wastedLabel);
        fields.add(toggleWrap);

        bar.add(fields, BorderLayout.CENTER);

        AppleButton addBtn = new AppleButton("+ Add Expense", AppleButton.Style.PRIMARY);
        addBtn.setPreferredSize(new Dimension(134, 36));
        addBtn.addActionListener(e -> onAddExpense());
        bar.add(addBtn, BorderLayout.EAST);

        // Only FOOD can be wasted
        categoryBox.addActionListener(e -> {
            boolean food = "FOOD".equals(categoryBox.getSelectedItem());
            wastedSwitch.setEnabled(food);
            wastedLabel.setForeground(food ? TEXT_SECONDARY : new Color(195, 195, 200));
            if (!food) {
                wastedSwitch.setSelected(false);
            }
        });

        return bar;
    }

    private RoundedSurface buildTransactionsCard() {
        RoundedSurface card = new RoundedSurface(20, BG_CARD, BORDER_HAIR, true);
        card.setLayout(new BorderLayout(0, 10));
        card.setBorder(BorderFactory.createEmptyBorder(15, 18, 13, 18));

        // Header with title, category filter pills, and Delete button
        JPanel head = new JPanel(new BorderLayout(10, 0));
        head.setOpaque(false);

        JPanel leftHead = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        leftHead.setOpaque(false);
        JLabel title = new JLabel("Recent Expenses");
        title.setFont(FONT_CARD_TITLE);
        title.setForeground(TEXT_PRIMARY);
        leftHead.add(title);
        leftHead.add(Box.createHorizontalStrut(4));

        String[] filterLabels = {"All", "Food", "Transport", "Other"};
        String[] filterValues = {"ALL", "FOOD", "TRANSPORT", "OTHER"};
        for (int i = 0; i < filterLabels.length; i++) {
            final String val = filterValues[i];
            FilterPillButton fb = new FilterPillButton(filterLabels[i], i == 0);
            fb.addActionListener(e -> {
                activeCategoryFilter = val;
                for (int j = 0; j < filterBtns.length; j++) {
                    filterBtns[j].setActive(filterValues[j].equals(val));
                }
                refreshTransactionsTable();
            });
            filterBtns[i] = fb;
            leftHead.add(fb);
        }
        head.add(leftHead, BorderLayout.WEST);

        AppleButton deleteBtn = new AppleButton("Delete", AppleButton.Style.DANGER);
        deleteBtn.setPreferredSize(new Dimension(78, 28));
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
        table.setRowHeight(40);
        table.setShowVerticalLines(false);
        table.setShowHorizontalLines(true);
        table.setGridColor(SEPARATOR);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setSelectionBackground(APPLE_BLUE_SOFT);
        table.setSelectionForeground(TEXT_PRIMARY);
        table.setBackground(BG_CARD);
        table.setFont(FONT_BODY);
        table.setFillsViewportHeight(true);

        // Subtle Apple row hover glow
        table.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                int r = table.rowAtPoint(new Point(e.getX(), e.getY()));
                if (r != hoveredTableRow) {
                    hoveredTableRow = r;
                    table.repaint();
                }
            }
        });
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseExited(MouseEvent e) {
                hoveredTableRow = -1;
                table.repaint();
            }
        });

        JTableHeader header = table.getTableHeader();
        header.setReorderingAllowed(false);
        header.setBackground(BG_CARD);
        header.setForeground(TEXT_TERTIARY);
        header.setFont(sfBold(10f));
        header.setPreferredSize(new Dimension(0, 26));
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, SEPARATOR));

        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val, boolean sel,
                                                           boolean foc, int row, int col) {
                JLabel l = (JLabel) super.getTableCellRendererComponent(t, val, sel, foc, row, col);
                l.setBackground(BG_CARD);
                l.setForeground(TEXT_TERTIARY);
                l.setFont(sfBold(10f));
                l.setBorder(BorderFactory.createEmptyBorder(0, 8, 4, 8));
                l.setHorizontalAlignment(col == 5 ? SwingConstants.RIGHT : SwingConstants.LEFT);
                return l;
            }
        });

        table.getColumnModel().getColumn(0).setPreferredWidth(36);
        table.getColumnModel().getColumn(0).setMaxWidth(42);
        table.getColumnModel().getColumn(1).setPreferredWidth(185);
        table.getColumnModel().getColumn(2).setPreferredWidth(104);
        table.getColumnModel().getColumn(3).setPreferredWidth(96);
        table.getColumnModel().getColumn(3).setMinWidth(90);
        table.getColumnModel().getColumn(4).setPreferredWidth(76);
        table.getColumnModel().getColumn(5).setPreferredWidth(88);

        table.getColumnModel().getColumn(0).setCellRenderer(new HoverTextRenderer(TEXT_TERTIARY, FONT_SMALL_MED, SwingConstants.LEFT));
        table.getColumnModel().getColumn(1).setCellRenderer(new WalletTitleRenderer());
        table.getColumnModel().getColumn(2).setCellRenderer(new CategoryPillRenderer());
        table.getColumnModel().getColumn(3).setCellRenderer(new HoverTextRenderer(TEXT_SECONDARY, FONT_SMALL, SwingConstants.LEFT));
        table.getColumnModel().getColumn(4).setCellRenderer(new WastedPillRenderer());
        table.getColumnModel().getColumn(5).setCellRenderer(new HoverTextRenderer(TEXT_PRIMARY, FONT_BODY_BOLD, SwingConstants.RIGHT));
    }

    private RoundedSurface buildRightInsightsCard() {
        RoundedSurface card = new RoundedSurface(20, BG_CARD, BORDER_HAIR, true);
        card.setLayout(new BorderLayout(0, 12));
        card.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));

        // Authentic macOS Segmented Control
        RoundedSurface seg = new RoundedSurface(11, BG_FILL, BG_FILL, false);
        seg.setLayout(new GridLayout(1, 2, 3, 0));
        seg.setBorder(BorderFactory.createEmptyBorder(3, 3, 3, 3));

        tabSummaryBtn = new SegmentedButton("Summary", true);
        tabAiBtn = new SegmentedButton("AI Tips", false);
        tabSummaryBtn.addActionListener(e -> showRightTab("SUMMARY"));
        tabAiBtn.addActionListener(e -> showRightTab("AI"));
        seg.add(tabSummaryBtn);
        seg.add(tabAiBtn);
        card.add(seg, BorderLayout.NORTH);

        // Summary tab (Apple Settings grouped-list look)
        JPanel summaryPanel = new JPanel(new BorderLayout(0, 10));
        summaryPanel.setOpaque(false);

        JPanel rows = new JPanel(new GridLayout(7, 1, 0, 0));
        rows.setOpaque(false);
        String[] labels = {
            "Total expenses", "Food", "Transport", "Other",
            "Total spent", "Remaining", "Food wasted (SDG 12)"
        };
        for (int i = 0; i < labels.length; i++) {
            summaryVals[i] = new JLabel("—");
            rows.add(makeSummaryRow(labels[i], summaryVals[i], i >= 4, i < labels.length - 1));
        }
        summaryPanel.add(rows, BorderLayout.CENTER);

        JPanel sBtns = new JPanel(new GridLayout(1, 2, 8, 0));
        sBtns.setOpaque(false);
        AppleButton saveRepBtn = new AppleButton("Export Report", AppleButton.Style.SECONDARY);
        saveRepBtn.setPreferredSize(new Dimension(0, 34));
        saveRepBtn.addActionListener(e -> onSaveReport());
        AppleButton quickAiBtn = new AppleButton("Get AI Tips", AppleButton.Style.AI_GRADIENT);
        quickAiBtn.setPreferredSize(new Dimension(0, 34));
        quickAiBtn.addActionListener(e -> {
            showRightTab("AI");
            onAiTips();
        });
        sBtns.add(saveRepBtn);
        sBtns.add(quickAiBtn);
        summaryPanel.add(sBtns, BorderLayout.SOUTH);

        // AI Tips tab
        JPanel aiPanel = new JPanel(new BorderLayout(0, 10));
        aiPanel.setOpaque(false);

        outputArea.setEditable(false);
        outputArea.setFont(FONT_BODY);
        outputArea.setForeground(TEXT_PRIMARY);
        outputArea.setBackground(BG_FILL);
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        outputArea.setBorder(BorderFactory.createEmptyBorder(12, 13, 12, 13));
        outputArea.setText("Tap \"Get AI Spending Tips\" for two personalised student money-saving tips based on your weekly totals (with automatic offline fallback).");

        RoundedSurface aiBoxWrap = new RoundedSurface(14, BG_FILL, BORDER_HAIR, false);
        aiBoxWrap.setLayout(new BorderLayout());
        aiBoxWrap.setBorder(BorderFactory.createEmptyBorder(2, 2, 2, 2));
        JScrollPane aiScroll = new JScrollPane(outputArea);
        aiScroll.setBorder(BorderFactory.createEmptyBorder());
        aiScroll.getViewport().setBackground(BG_FILL);
        styleScrollPane(aiScroll);
        aiBoxWrap.add(aiScroll, BorderLayout.CENTER);
        aiPanel.add(aiBoxWrap, BorderLayout.CENTER);

        aiButton = new AppleButton("Get AI Spending Tips", AppleButton.Style.AI_GRADIENT);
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

    private JPanel makeSummaryRow(String key, JLabel val, boolean emphasize, boolean bottomRule) {
        JPanel p = new JPanel(new BorderLayout());
        p.setOpaque(false);
        if (bottomRule) {
            p.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 1, 0, SEPARATOR),
                    BorderFactory.createEmptyBorder(4, 2, 4, 2)));
        } else {
            p.setBorder(BorderFactory.createEmptyBorder(4, 2, 4, 2));
        }
        JLabel k = new JLabel(key);
        k.setFont(emphasize ? FONT_SMALL_BOLD : FONT_SMALL_MED);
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
        page.setBorder(BorderFactory.createEmptyBorder(0, 26, 16, 26));

        // Left: Weekly Summary Report card
        RoundedSurface sumCard = new RoundedSurface(20, BG_CARD, BORDER_HAIR, true);
        sumCard.setLayout(new BorderLayout(0, 12));
        sumCard.setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));

        JPanel sStack = new JPanel();
        sStack.setLayout(new BoxLayout(sStack, BoxLayout.Y_AXIS));
        sStack.setOpaque(false);
        JLabel sTitle = new JLabel("Weekly Summary Report");
        sTitle.setFont(sfBold(17f));
        sTitle.setForeground(TEXT_PRIMARY);
        JLabel sSub = new JLabel("Formatted report appended to summary.txt");
        sSub.setFont(FONT_SMALL);
        sSub.setForeground(TEXT_TERTIARY);
        sStack.add(sTitle);
        sStack.add(Box.createVerticalStrut(2));
        sStack.add(sSub);
        sumCard.add(sStack, BorderLayout.NORTH);

        advisorSummaryArea.setEditable(false);
        advisorSummaryArea.setFont(FONT_BODY_MED);
        advisorSummaryArea.setForeground(TEXT_PRIMARY);
        advisorSummaryArea.setBackground(BG_FILL);
        advisorSummaryArea.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        RoundedSurface sWrap = new RoundedSurface(14, BG_FILL, BORDER_HAIR, false);
        sWrap.setLayout(new BorderLayout());
        sWrap.setBorder(BorderFactory.createEmptyBorder(2, 2, 2, 2));
        JScrollPane sScroll = new JScrollPane(advisorSummaryArea);
        sScroll.setBorder(BorderFactory.createEmptyBorder());
        sScroll.getViewport().setBackground(BG_FILL);
        styleScrollPane(sScroll);
        sWrap.add(sScroll, BorderLayout.CENTER);
        sumCard.add(sWrap, BorderLayout.CENTER);

        JPanel sBtns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        sBtns.setOpaque(false);
        AppleButton refreshBtn = new AppleButton("Refresh", AppleButton.Style.SECONDARY);
        refreshBtn.setPreferredSize(new Dimension(96, 34));
        refreshBtn.addActionListener(e -> onShowSummary());
        AppleButton exportBtn = new AppleButton("Save to summary.txt", AppleButton.Style.PRIMARY);
        exportBtn.setPreferredSize(new Dimension(156, 34));
        exportBtn.addActionListener(e -> onSaveReport());
        sBtns.add(refreshBtn);
        sBtns.add(exportBtn);
        sumCard.add(sBtns, BorderLayout.SOUTH);

        // Right: AI Spending Advisor card
        RoundedSurface aiCard = new RoundedSurface(20, BG_CARD, BORDER_HAIR, true);
        aiCard.setLayout(new BorderLayout(0, 12));
        aiCard.setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));

        JPanel aStack = new JPanel();
        aStack.setLayout(new BoxLayout(aStack, BoxLayout.Y_AXIS));
        aStack.setOpaque(false);
        JLabel aTitle = new JLabel("AI Spending Advisor");
        aTitle.setFont(sfBold(17f));
        aTitle.setForeground(TEXT_PRIMARY);
        JLabel aSub = new JLabel("Powered by ILMU API · Automatic rule-based offline fallback");
        aSub.setFont(FONT_SMALL);
        aSub.setForeground(TEXT_TERTIARY);
        aStack.add(aTitle);
        aStack.add(Box.createVerticalStrut(2));
        aStack.add(aSub);
        aiCard.add(aStack, BorderLayout.NORTH);

        advisorTipsArea.setEditable(false);
        advisorTipsArea.setFont(sfRegular(14.5f));
        advisorTipsArea.setForeground(TEXT_PRIMARY);
        advisorTipsArea.setBackground(BG_FILL);
        advisorTipsArea.setLineWrap(true);
        advisorTipsArea.setWrapStyleWord(true);
        advisorTipsArea.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        advisorTipsArea.setText("Tap \"Get AI Spending Tips\" to analyse your weekly spending and SDG 12 food waste.");
        RoundedSurface aWrap = new RoundedSurface(14, BG_FILL, BORDER_HAIR, false);
        aWrap.setLayout(new BorderLayout());
        aWrap.setBorder(BorderFactory.createEmptyBorder(2, 2, 2, 2));
        JScrollPane aScroll = new JScrollPane(advisorTipsArea);
        aScroll.setBorder(BorderFactory.createEmptyBorder());
        aScroll.getViewport().setBackground(BG_FILL);
        styleScrollPane(aScroll);
        aWrap.add(aScroll, BorderLayout.CENTER);
        aiCard.add(aWrap, BorderLayout.CENTER);

        JPanel aBtns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        aBtns.setOpaque(false);
        advisorAiButton = new AppleButton("Get AI Spending Tips", AppleButton.Style.AI_GRADIENT);
        advisorAiButton.setPreferredSize(new Dimension(172, 34));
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
        bar.setBorder(BorderFactory.createEmptyBorder(0, 26, 10, 26));

        JPanel inner = new JPanel(new FlowLayout(FlowLayout.LEFT, 7, 0));
        inner.setOpaque(false);
        inner.add(new ColorDot(APPLE_GREEN, 7));
        statusLabel.setFont(FONT_CAPTION);
        statusLabel.setForeground(TEXT_SECONDARY);
        inner.add(statusLabel);
        bar.add(inner, BorderLayout.WEST);

        JLabel hint = new JLabel("Auto-saves on exit · Pure Java 17");
        hint.setFont(FONT_CAPTION);
        hint.setForeground(TEXT_TERTIARY);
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

        // Header
        String wk = m.getWeekStart();
        weekBadgeLabel.setText(wk == null || wk.isEmpty() ? "Current Week" : "Week of " + wk);
        if (budget > 0) {
            budgetField.setText(ExpenseManager.twoDp(budget));
        }

        // KPI Apple Widgets
        budgetLabel.setText(ExpenseManager.money(budget));
        budgetSubLabel.setText(budget > 0 ? "Target set for this week" : "Set a weekly budget above");

        spentLabel.setText(ExpenseManager.money(spent));
        double usedRatio = budget > 0 ? Math.min(1.0, spent / budget) : 0.0;
        long usedPct = budget > 0 ? Math.round(spent / budget * 100.0) : 0;
        spentSubLabel.setText(budget > 0 ? usedPct + "% of budget used" : "No budget set");
        budgetMeter.setProgress(usedRatio, remaining < 0 ? APPLE_RED : CAT_FOOD);

        remainingLabel.setText(ExpenseManager.money(remaining));
        remainingLabel.setForeground(remaining < 0 ? APPLE_RED : APPLE_GREEN);
        remainingSubLabel.setText(count + (count == 1 ? " expense logged" : " expenses logged"));

        wasteLabel.setText(ExpenseManager.money(waste));
        wasteLabel.setForeground(waste > 0 ? APPLE_RED : APPLE_GREEN);
        long wastePct = food > 0 ? Math.round(waste / food * 100.0) : 0;
        wasteSubLabel.setText(food > 0 ? wastePct + "% of food spend" : "Zero waste this week");

        // Spending Ring & Category Legend
        ringPanel.setData(food, transport, other, spent, budget);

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
            wasteBannerCard.setColors(APPLE_RED_BG, new Color(255, 214, 212));
            wasteBannerLabel.setForeground(APPLE_RED);
            wasteBannerLabel.setText("SDG 12 · " + ExpenseManager.money(waste)
                    + " (" + wastePct + "% of food spend) thrown away this week");
        } else {
            wasteBannerCard.setColors(APPLE_GREEN_BG, new Color(204, 238, 214));
            wasteBannerLabel.setForeground(APPLE_GREEN);
            wasteBannerLabel.setText("SDG 12 · Zero food waste recorded this week");
        }

        // Right Summary panel
        summaryVals[0].setText(String.valueOf(count));
        summaryVals[1].setText(ExpenseManager.money(food));
        summaryVals[2].setText(ExpenseManager.money(transport));
        summaryVals[3].setText(ExpenseManager.money(other));
        summaryVals[4].setText(ExpenseManager.money(spent));
        summaryVals[5].setText(ExpenseManager.money(remaining));
        summaryVals[5].setForeground(remaining < 0 ? APPLE_RED : APPLE_GREEN);
        summaryVals[6].setText(ExpenseManager.money(waste));
        summaryVals[6].setForeground(waste > 0 ? APPLE_RED : APPLE_GREEN);

        advisorSummaryArea.setText(app.getSummary());
        refreshTransactionsTable();
    }

    /** Populates the Transactions table using plain arrays (filtered by activeCategoryFilter). */
    private void refreshTransactionsTable() {
        tableModel.setRowCount(0);
        Expense[] all = app.getManager().getAllExpenses();
        for (int i = 0; i < all.length; i++) {
            Expense e = all[i];
            if (!"ALL".equals(activeCategoryFilter)
                    && !activeCategoryFilter.equals(e.getCategory())) {
                continue;
            }
            tableModel.addRow(new Object[]{
                "#" + e.getId(),
                e.getCategory() + "|" + e.getDescription(),
                e.getCategory(),
                e.getDate(),
                e.isWasted() ? "Wasted" : "",
                ExpenseManager.money(e.getAmount())
            });
        }
    }

    /** "Update" weekly budget button. */
    private void onSetBudget() {
        try {
            app.setBudget(budgetField.getText());
            setStatus("Budget updated to " + ExpenseManager.money(app.getManager().getBudget())
                    + " for the week of " + app.getManager().getWeekStart() + ".");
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
                    descriptionField.getText(), amountField.getText(), wastedSwitch.isSelected());
            setStatus("Added: " + e);
            descriptionField.setText("");
            amountField.setText("");
            wastedSwitch.setSelected(false);
            refreshDashboard();
        } catch (InvalidInputException ex) {
            showError("Input error", ex.getMessage());
        } catch (InvalidAmountException ex) {
            showError("Amount error", ex.getMessage());
        }
    }

    /** "Delete" button: deletes the selected expense row. */
    private void onDeleteSelected() {
        int row = table.getSelectedRow();
        if (row == -1) {
            showError("Nothing selected", "Select an expense in Recent Expenses first.");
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

    /** Refreshes the weekly summary display. */
    private void onShowSummary() {
        advisorSummaryArea.setText(app.getSummary());
        setStatus("Weekly summary updated.");
    }

    /** Appends the weekly summary report to summary.txt. */
    private void onSaveReport() {
        String msg = app.saveSummaryReport();
        setStatus(msg);
        JOptionPane.showMessageDialog(this, msg, "Summary Report", JOptionPane.INFORMATION_MESSAGE);
    }

    /** "Get AI Spending Tips" button: runs on a background thread so the UI never freezes. */
    private void onAiTips() {
        aiButton.setEnabled(false);
        advisorAiButton.setEnabled(false);
        String loading = "Asking the AI advisor... (this may take a few seconds)";
        outputArea.setText(loading);
        advisorTipsArea.setText(loading);
        setStatus("Contacting AI advisor...");

        new Thread(() -> {
            String tips = app.getSpendingTips();          // slow network call off EDT
            SwingUtilities.invokeLater(() -> {           // back on Event Dispatch Thread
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

    /** "Start New Week": saves summary, clears expenses, keeps budget. */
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

    /** Saves automatically when the window closes. */
    private void onExit() {
        System.out.println(app.saveData());
        dispose();
        System.exit(0);
    }

    /** Shows a clean warning dialog when a custom exception is caught. */
    private void showError(String title, String message) {
        JOptionPane.showMessageDialog(this, message, title, JOptionPane.WARNING_MESSAGE);
    }

    private void styleComboBox(JComboBox<String> box) {
        box.setFont(FONT_SMALL_BOLD);
        box.setForeground(TEXT_PRIMARY);
        box.setBackground(BG_FILL);
        box.setBorder(BorderFactory.createLineBorder(BORDER_HAIR, 1));
        box.setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton arrow = new JButton() {
                    @Override
                    protected void paintComponent(Graphics g) {
                        Graphics2D g2 = (Graphics2D) g.create();
                        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                        g2.setColor(BG_FILL);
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
                l.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
                if (isSelected) {
                    l.setBackground(APPLE_BLUE_SOFT);
                    l.setForeground(APPLE_BLUE);
                } else {
                    l.setBackground(BG_CARD);
                    l.setForeground(TEXT_PRIMARY);
                }
                return l;
            }
        });
    }

    private void styleScrollPane(JScrollPane scroll) {
        scroll.getVerticalScrollBar().setPreferredSize(new Dimension(6, 0));
        scroll.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = BORDER_HAIR;
                this.trackColor = BG_CARD;
            }

            @Override
            protected JButton createDecreaseButton(int orientation) {
                return zeroBtn();
            }

            @Override
            protected JButton createIncreaseButton(int orientation) {
                return zeroBtn();
            }

            private JButton zeroBtn() {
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
                g2.setColor(new Color(209, 209, 214));
                g2.fill(new RoundRectangle2D.Double(r.x, r.y + 2, r.width, r.height - 4, 6, 6));
                g2.dispose();
            }

            @Override
            protected void paintTrack(Graphics g, JComponent c, java.awt.Rectangle r) {
                // Transparent minimal track
            }
        });
    }

    // =========================================================================
    // APPLE-GRADE CUSTOM JAVA2D COMPONENTS (PURE SWING, ZERO COLLECTIONS)
    // =========================================================================

    /** Elevated continuous-radius white surface with whisper-soft Apple shadow. */
    private static class RoundedSurface extends JPanel {
        private final int radius;
        private Color fill;
        private Color stroke;
        private final boolean shadow;

        RoundedSurface(int radius, Color fill, Color stroke, boolean shadow) {
            this.radius = radius;
            this.fill = fill;
            this.stroke = stroke;
            this.shadow = shadow;
            setOpaque(false);
        }

        void setColors(Color fill, Color stroke) {
            this.fill = fill;
            this.stroke = stroke;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth();
            int h = getHeight();
            if (shadow) {
                g2.setColor(new Color(0, 0, 0, 8));
                g2.fill(new RoundRectangle2D.Double(1, 3, w - 2, h - 3, radius, radius));
                g2.setColor(new Color(0, 0, 0, 5));
                g2.fill(new RoundRectangle2D.Double(0, 1, w, h - 1, radius, radius));
            }
            int bh = shadow ? h - 3 : h - 1;
            g2.setColor(fill);
            g2.fill(new RoundRectangle2D.Double(0.5, 0.5, w - 1, bh, radius, radius));
            g2.setColor(stroke);
            g2.setStroke(new BasicStroke(1f));
            g2.draw(new RoundRectangle2D.Double(0.5, 0.5, w - 1.5, bh - 0.5, radius, radius));
            g2.dispose();
            super.paintComponent(g);
        }
    }

    /** macOS-style gradient squircle app icon with crisp white wallet emblem. */
    private static class AppIconMark extends JComponent {
        AppIconMark() {
            setPreferredSize(new Dimension(34, 34));
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setPaint(new GradientPaint(0, 0, APPLE_BLUE, 34, 34, APPLE_INDIGO));
            g2.fill(new RoundRectangle2D.Double(0, 0, 34, 34, 10, 10));
            // Crisp white Apple Wallet-style stacked cards glyph
            g2.setColor(new Color(255, 255, 255, 130));
            g2.fill(new RoundRectangle2D.Double(8, 8, 18, 6, 3, 3));
            g2.setColor(new Color(255, 255, 255, 190));
            g2.fill(new RoundRectangle2D.Double(8, 11.5, 18, 6, 3, 3));
            g2.setColor(Color.WHITE);
            g2.fill(new RoundRectangle2D.Double(7, 15, 20, 11, 4, 4));
            g2.setColor(APPLE_BLUE);
            g2.fill(new Ellipse2D.Double(14.5, 18.5, 5, 4));
            g2.dispose();
        }
    }

    /** Circular tinted vector icon badge for each Apple KPI widget tile. */
    private static class WidgetBadge extends JComponent {
        enum Kind { WALLET, CHART, CHECK, LEAF }

        private final Color bg;
        private final Color fg;
        private final Kind kind;

        WidgetBadge(Color bg, Color fg, Kind kind) {
            this.bg = bg;
            this.fg = fg;
            this.kind = kind;
            setPreferredSize(new Dimension(24, 24));
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(bg);
            g2.fill(new Ellipse2D.Double(0, 0, 24, 24));
            g2.setColor(fg);
            g2.setStroke(new BasicStroke(1.6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            if (kind == Kind.WALLET) {
                g2.draw(new RoundRectangle2D.Double(6, 8, 12, 8.5, 3, 3));
                g2.fill(new Ellipse2D.Double(13.5, 11, 2.2, 2.2));
            } else if (kind == Kind.CHART) {
                g2.draw(new Line2D.Double(8, 16, 8, 12));
                g2.draw(new Line2D.Double(12, 16, 12, 8));
                g2.draw(new Line2D.Double(16, 16, 16, 10.5));
            } else if (kind == Kind.CHECK) {
                g2.draw(new Line2D.Double(7.5, 12.2, 10.7, 15.2));
                g2.draw(new Line2D.Double(10.7, 15.2, 16.5, 9.2));
            } else {
                g2.draw(new Ellipse2D.Double(7.5, 7.5, 9, 9));
                g2.draw(new Line2D.Double(12, 9.5, 12, 12.5));
                g2.fill(new Ellipse2D.Double(11.1, 14, 1.8, 1.8));
            }
            g2.dispose();
        }
    }

    /** Crisp anti-aliased colored dot. */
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

    /** Slim Apple-style capsule progress bar. */
    private static class CapsuleMeter extends JComponent {
        private double progress = 0.0;
        private Color fill;

        CapsuleMeter(Color fill) {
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
            g2.setColor(BG_FILL);
            g2.fill(new RoundRectangle2D.Double(0, 0, w, h, h, h));
            int fw = (int) Math.round(w * progress);
            if (fw > 0) {
                g2.setColor(fill);
                g2.fill(new RoundRectangle2D.Double(0, 0, Math.max(h, fw), h, h, h));
            }
            g2.dispose();
        }
    }

    /** Genuine iOS/macOS sliding toggle switch painted in Graphics2D (replaces checkbox). */
    private static class AppleToggleSwitch extends JComponent {
        private boolean selected = false;

        AppleToggleSwitch() {
            setPreferredSize(new Dimension(38, 22));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (isEnabled()) {
                        selected = !selected;
                        repaint();
                    }
                }
            });
        }

        boolean isSelected() {
            return selected;
        }

        void setSelected(boolean selected) {
            this.selected = selected;
            repaint();
        }

        @Override
        public void setEnabled(boolean enabled) {
            super.setEnabled(enabled);
            setCursor(enabled ? Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
                    : Cursor.getDefaultCursor());
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth();
            int h = getHeight();
            Color track = !isEnabled()
                    ? new Color(235, 235, 240)
                    : (selected ? APPLE_RED : new Color(216, 216, 222));
            g2.setColor(track);
            g2.fill(new RoundRectangle2D.Double(0, 0, w, h, h, h));

            int knobSize = h - 4;
            int kx = selected ? (w - knobSize - 2) : 2;
            g2.setColor(new Color(0, 0, 0, 26));
            g2.fill(new Ellipse2D.Double(kx, 2.8, knobSize, knobSize));
            g2.setColor(Color.WHITE);
            g2.fill(new Ellipse2D.Double(kx, 2, knobSize, knobSize));
            g2.dispose();
        }
    }

    /** Apple Card / Activity-style rounded-cap spending ring painted in Graphics2D. */
    private static class SpendingRingPanel extends JPanel {
        private double food;
        private double transport;
        private double other;
        private double total;
        private double budget;

        SpendingRingPanel() {
            setOpaque(false);
        }

        void setData(double food, double transport, double other, double total, double budget) {
            this.food = food;
            this.transport = transport;
            this.other = other;
            this.total = total;
            this.budget = budget;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);

            int size = Math.min(getWidth(), getHeight()) - 20;
            int x = (getWidth() - size) / 2;
            int y = (getHeight() - size) / 2;
            float strokeW = 14f;

            // Subtle track ring
            g2.setStroke(new BasicStroke(strokeW, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.setColor(BG_FILL);
            g2.draw(new Arc2D.Double(x, y, size, size, 0, 360, Arc2D.OPEN));

            if (total > 0.001) {
                double[] vals = {food, transport, other};
                Color[] cols = {CAT_FOOD, CAT_TRANSPORT, CAT_OTHER};
                int activeSlices = 0;
                for (int i = 0; i < vals.length; i++) {
                    if (vals[i] > 0.001) {
                        activeSlices++;
                    }
                }
                double gap = activeSlices > 1 ? 14.0 : 0.0;
                double start = 90.0;
                for (int i = 0; i < vals.length; i++) {
                    if (vals[i] <= 0.001) {
                        continue;
                    }
                    double sweep = (vals[i] / total) * 360.0;
                    double drawSweep = Math.max(4.0, sweep - gap);
                    g2.setColor(cols[i]);
                    g2.draw(new Arc2D.Double(x, y, size, size, start - gap / 2.0, -drawSweep, Arc2D.OPEN));
                    start -= sweep;
                }
            }

            // Center figure + subtle budget sub-label
            int cx = getWidth() / 2;
            int cy = getHeight() / 2;
            String amtText = ExpenseManager.money(total);
            String capText = budget > 0 ? "of " + ExpenseManager.money(budget) : "Total Spent";

            g2.setFont(sfBold(16.5f));
            FontMetrics fmA = g2.getFontMetrics();
            g2.setColor(TEXT_PRIMARY);
            g2.drawString(amtText, cx - fmA.stringWidth(amtText) / 2, cy + 2);

            g2.setFont(FONT_CAPTION);
            FontMetrics fmC = g2.getFontMetrics();
            g2.setColor(TEXT_TERTIARY);
            g2.drawString(capText, cx - fmC.stringWidth(capText) / 2, cy + 17);

            g2.dispose();
        }
    }

    /** Apple-style pill button: PRIMARY (Apple Blue), AI_GRADIENT (Apple Intelligence), SECONDARY, DANGER. */
    private static class AppleButton extends JButton {
        enum Style { PRIMARY, AI_GRADIENT, SECONDARY, DANGER }

        private final Style style;
        private boolean hovered = false;

        AppleButton(String text, Style style) {
            super(text);
            this.style = style;
            setFont(FONT_SMALL_MED);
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
            int r = h; // true capsule pill

            Color fg;
            Color border = null;
            if (!isEnabled()) {
                g2.setColor(BG_FILL);
                g2.fill(new RoundRectangle2D.Double(0, 0, w, h, r, r));
                fg = TEXT_TERTIARY;
            } else if (style == Style.AI_GRADIENT) {
                Color c1 = hovered ? new Color(0, 102, 230) : APPLE_BLUE;
                Color c2 = hovered ? new Color(150, 62, 200) : APPLE_INDIGO;
                g2.setPaint(new GradientPaint(0, 0, c1, w, h, c2));
                g2.fill(new RoundRectangle2D.Double(0, 0, w, h, r, r));
                fg = Color.WHITE;
            } else if (style == Style.PRIMARY) {
                g2.setColor(hovered ? APPLE_BLUE_HOVER : APPLE_BLUE);
                g2.fill(new RoundRectangle2D.Double(0, 0, w, h, r, r));
                fg = Color.WHITE;
            } else if (style == Style.DANGER) {
                g2.setColor(hovered ? APPLE_RED_BG : BG_CARD);
                g2.fill(new RoundRectangle2D.Double(0, 0, w, h, r, r));
                fg = APPLE_RED;
                border = new Color(255, 205, 202);
            } else {
                g2.setColor(hovered ? BG_FILL : BG_CARD);
                g2.fill(new RoundRectangle2D.Double(0, 0, w, h, r, r));
                fg = TEXT_PRIMARY;
                border = BORDER_HAIR;
            }

            if (border != null) {
                g2.setColor(border);
                g2.draw(new RoundRectangle2D.Double(0.5, 0.5, w - 1, h - 1, r, r));
            }

            g2.setFont(getFont());
            FontMetrics fm = g2.getFontMetrics();
            String txt = getText();
            g2.setColor(fg);
            g2.drawString(txt, (w - fm.stringWidth(txt)) / 2, (h - fm.getHeight()) / 2 + fm.getAscent());
            g2.dispose();
        }
    }

    /** macOS sidebar navigation row with crisp Graphics2D vector icon. */
    private static class SidebarButton extends JButton {
        enum IconType { GRID, SPARKLE, SAVE, DOC, REFRESH }

        private final IconType iconType;
        private boolean active;
        private boolean hovered;

        SidebarButton(String text, IconType iconType, boolean active) {
            super(text);
            this.iconType = iconType;
            this.active = active;
            setFont(FONT_BODY_MED);
            setHorizontalAlignment(SwingConstants.LEFT);
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setOpaque(false);
            setAlignmentX(Component.LEFT_ALIGNMENT);
            setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
            setPreferredSize(new Dimension(200, 36));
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
                g2.setColor(APPLE_BLUE_SOFT);
                g2.fill(new RoundRectangle2D.Double(0, 0, w, h, 10, 10));
            } else if (hovered) {
                g2.setColor(BG_FILL);
                g2.fill(new RoundRectangle2D.Double(0, 0, w, h, 10, 10));
            }

            Color fg = active ? APPLE_BLUE : TEXT_SECONDARY;
            drawIcon(g2, 13, (h - 14) / 2, fg);

            g2.setFont(active ? FONT_BODY_BOLD : FONT_BODY_MED);
            g2.setColor(active ? APPLE_BLUE : TEXT_PRIMARY);
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(getText(), 36, (h - fm.getHeight()) / 2 + fm.getAscent());
            g2.dispose();
        }

        private void drawIcon(Graphics2D g2, int x, int y, Color c) {
            g2.setColor(c);
            g2.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            if (iconType == IconType.GRID) {
                g2.draw(new RoundRectangle2D.Double(x, y, 5.5, 5.5, 1.5, 1.5));
                g2.draw(new RoundRectangle2D.Double(x + 8, y, 5.5, 5.5, 1.5, 1.5));
                g2.draw(new RoundRectangle2D.Double(x, y + 8, 5.5, 5.5, 1.5, 1.5));
                g2.draw(new RoundRectangle2D.Double(x + 8, y + 8, 5.5, 5.5, 1.5, 1.5));
            } else if (iconType == IconType.SPARKLE) {
                g2.drawLine(x + 7, y + 1, x + 7, y + 13);
                g2.drawLine(x + 1, y + 7, x + 13, y + 7);
                g2.drawLine(x + 3, y + 3, x + 11, y + 11);
                g2.drawLine(x + 11, y + 3, x + 3, y + 11);
            } else if (iconType == IconType.SAVE) {
                g2.draw(new RoundRectangle2D.Double(x + 1, y + 1, 12, 12, 2.5, 2.5));
                g2.draw(new Line2D.Double(x + 4, y + 1, x + 4, y + 5.5));
                g2.draw(new Line2D.Double(x + 10, y + 1, x + 10, y + 5.5));
                g2.draw(new Line2D.Double(x + 4, y + 5.5, x + 10, y + 5.5));
            } else if (iconType == IconType.DOC) {
                g2.draw(new RoundRectangle2D.Double(x + 2, y + 1, 10, 12, 2, 2));
                g2.draw(new Line2D.Double(x + 4.5, y + 5, x + 9.5, y + 5));
                g2.draw(new Line2D.Double(x + 4.5, y + 8.5, x + 9.5, y + 8.5));
            } else {
                g2.draw(new Arc2D.Double(x + 1, y + 1, 12, 12, 35, 290, Arc2D.OPEN));
                g2.draw(new Line2D.Double(x + 10.5, y + 1.5, x + 13, y + 4));
                g2.draw(new Line2D.Double(x + 13, y + 4, x + 9.5, y + 5));
            }
        }
    }

    /** Compact category filter pill in the Recent Expenses header. */
    private static class FilterPillButton extends JButton {
        private boolean active;
        private boolean hovered;

        FilterPillButton(String text, boolean active) {
            super(text);
            this.active = active;
            setFont(FONT_CAPTION);
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setOpaque(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            FontMetrics fm = getFontMetrics(FONT_SMALL_MED);
            setPreferredSize(new Dimension(fm.stringWidth(text) + 22, 25));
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
                g2.setColor(TEXT_PRIMARY);
                g2.fill(new RoundRectangle2D.Double(0, 0, w, h, h, h));
            } else {
                g2.setColor(hovered ? BORDER_HAIR : BG_FILL);
                g2.fill(new RoundRectangle2D.Double(0, 0, w, h, h, h));
            }
            g2.setFont(FONT_SMALL_MED);
            g2.setColor(active ? Color.WHITE : TEXT_SECONDARY);
            FontMetrics fm = g2.getFontMetrics();
            String t = getText();
            g2.drawString(t, (w - fm.stringWidth(t)) / 2, (h - fm.getHeight()) / 2 + fm.getAscent());
            g2.dispose();
        }
    }

    /** macOS segmented control button with white raised active pill. */
    private static class SegmentedButton extends JButton {
        private boolean active;

        SegmentedButton(String text, boolean active) {
            super(text);
            this.active = active;
            setFont(FONT_SMALL_MED);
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
                g2.setColor(new Color(0, 0, 0, 12));
                g2.fill(new RoundRectangle2D.Double(0, 1, w, h - 1, 9, 9));
                g2.setColor(BG_CARD);
                g2.fill(new RoundRectangle2D.Double(0, 0, w, h - 1, 9, 9));
            }
            g2.setFont(active ? FONT_SMALL_BOLD : FONT_SMALL_MED);
            g2.setColor(active ? TEXT_PRIMARY : TEXT_SECONDARY);
            FontMetrics fm = g2.getFontMetrics();
            String t = getText();
            g2.drawString(t, (w - fm.stringWidth(t)) / 2, (h - fm.getHeight()) / 2 + fm.getAscent());
            g2.dispose();
        }
    }

    /** Clean Apple input field with rounded capsule background and Apple Blue focus ring. */
    private static class AppleTextField extends JTextField {
        private final String placeholder;
        private boolean focused = false;

        AppleTextField(String placeholder, int cols) {
            super(cols);
            this.placeholder = placeholder;
            setOpaque(false);
            setFont(FONT_BODY);
            setForeground(TEXT_PRIMARY);
            setCaretColor(APPLE_BLUE);
            setBorder(BorderFactory.createEmptyBorder(4, 11, 4, 11));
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
            g2.setColor(focused ? BG_CARD : BG_FILL);
            g2.fill(new RoundRectangle2D.Double(0.5, 0.5, w - 1, h - 1, 11, 11));
            if (focused) {
                g2.setColor(APPLE_BLUE);
                g2.setStroke(new BasicStroke(1.6f));
                g2.draw(new RoundRectangle2D.Double(1, 1, w - 2, h - 2, 11, 11));
            } else {
                g2.setColor(BORDER_HAIR);
                g2.setStroke(new BasicStroke(1f));
                g2.draw(new RoundRectangle2D.Double(0.5, 0.5, w - 1, h - 1, 11, 11));
            }
            g2.dispose();

            super.paintComponent(g);

            if (getText().isEmpty() && placeholder != null && !placeholder.isEmpty()) {
                Graphics2D g3 = (Graphics2D) g.create();
                g3.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);
                g3.setColor(TEXT_TERTIARY);
                g3.setFont(FONT_SMALL);
                FontMetrics fm = g3.getFontMetrics();
                g3.drawString(placeholder, 12, (h - fm.getHeight()) / 2 + fm.getAscent());
                g3.dispose();
            }
        }
    }

    /** Clean hover-aware text renderer for table cells. */
    private class HoverTextRenderer extends DefaultTableCellRenderer {
        private final Color color;
        private final Font font;
        private final int align;

        HoverTextRenderer(Color color, Font font, int align) {
            this.color = color;
            this.font = font;
            this.align = align;
        }

        @Override
        public Component getTableCellRendererComponent(JTable t, Object value,
                                                       boolean isSelected, boolean hasFocus, int row, int column) {
            JLabel l = (JLabel) super.getTableCellRendererComponent(t, value, isSelected, false, row, column);
            l.setForeground(color);
            l.setFont(font);
            l.setHorizontalAlignment(align);
            l.setBackground(isSelected ? APPLE_BLUE_SOFT : (row == hoveredTableRow ? BG_HOVER : BG_CARD));
            l.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
            return l;
        }
    }

    /** Apple Wallet-style row title with a circular tinted vector category icon on the left. */
    private class WalletTitleRenderer extends DefaultTableCellRenderer {
        private String category = "OTHER";
        private String desc = "";
        private Color rowBg = BG_CARD;

        @Override
        public Component getTableCellRendererComponent(JTable t, Object value,
                                                       boolean isSelected, boolean hasFocus, int row, int column) {
            rowBg = isSelected ? APPLE_BLUE_SOFT : (row == hoveredTableRow ? BG_HOVER : BG_CARD);
            String raw = value == null ? "" : value.toString();
            int bar = raw.indexOf('|');
            if (bar > 0) {
                category = raw.substring(0, bar);
                desc = raw.substring(bar + 1);
            } else {
                category = "OTHER";
                desc = raw;
            }
            setText("");
            setOpaque(true);
            setBackground(rowBg);
            return this;
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);
            g2.setColor(rowBg);
            g2.fillRect(0, 0, getWidth(), getHeight());

            Color cBg = "FOOD".equals(category) ? CAT_FOOD_BG
                    : ("TRANSPORT".equals(category) ? CAT_TRANSPORT_BG : CAT_OTHER_BG);
            Color cFg = "FOOD".equals(category) ? CAT_FOOD
                    : ("TRANSPORT".equals(category) ? CAT_TRANSPORT : CAT_OTHER);

            int cy = (getHeight() - 24) / 2;
            g2.setColor(cBg);
            g2.fill(new Ellipse2D.Double(6, cy, 24, 24));
            g2.setColor(cFg);
            g2.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            if ("FOOD".equals(category)) {
                g2.draw(new Ellipse2D.Double(13, cy + 7, 10, 10));
                g2.fill(new Ellipse2D.Double(16.5, cy + 10.5, 3, 3));
            } else if ("TRANSPORT".equals(category)) {
                g2.draw(new RoundRectangle2D.Double(12.5, cy + 7.5, 11, 7.5, 2.5, 2.5));
                g2.fill(new Ellipse2D.Double(14, cy + 15.8, 2.4, 2.4));
                g2.fill(new Ellipse2D.Double(19.6, cy + 15.8, 2.4, 2.4));
            } else {
                g2.draw(new RoundRectangle2D.Double(13, cy + 7.5, 10, 9.5, 2.5, 2.5));
                g2.draw(new Line2D.Double(15.5, cy + 11, 20.5, cy + 11));
                g2.draw(new Line2D.Double(15.5, cy + 14, 18.5, cy + 14));
            }

            g2.setFont(FONT_BODY_MED);
            g2.setColor(TEXT_PRIMARY);
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(desc, 38, (getHeight() - fm.getHeight()) / 2 + fm.getAscent());
            g2.dispose();
        }
    }

    /** Paints FOOD / TRANSPORT / OTHER as subtle Apple-tinted rounded pills. */
    private class CategoryPillRenderer extends DefaultTableCellRenderer {
        private Color pillBg = BG_FILL;
        private Color pillFg = TEXT_PRIMARY;
        private String badgeText = "";
        private Color rowBg = BG_CARD;

        @Override
        public Component getTableCellRendererComponent(JTable t, Object value,
                                                       boolean isSelected, boolean hasFocus, int row, int column) {
            rowBg = isSelected ? APPLE_BLUE_SOFT : (row == hoveredTableRow ? BG_HOVER : BG_CARD);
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
            setBackground(rowBg);
            return this;
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);
            g2.setColor(rowBg);
            g2.fillRect(0, 0, getWidth(), getHeight());

            g2.setFont(sfMedium(11f));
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

    /** Paints "Wasted" as a clean Apple Red pill badge. */
    private class WastedPillRenderer extends DefaultTableCellRenderer {
        private boolean wasted = false;
        private Color rowBg = BG_CARD;

        @Override
        public Component getTableCellRendererComponent(JTable t, Object value,
                                                       boolean isSelected, boolean hasFocus, int row, int column) {
            rowBg = isSelected ? APPLE_BLUE_SOFT : (row == hoveredTableRow ? BG_HOVER : BG_CARD);
            wasted = value != null && !value.toString().isEmpty();
            setText("");
            setOpaque(true);
            setBackground(rowBg);
            return this;
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);
            g2.setColor(rowBg);
            g2.fillRect(0, 0, getWidth(), getHeight());

            if (wasted) {
                String txt = "Wasted";
                g2.setFont(sfMedium(11f));
                FontMetrics fm = g2.getFontMetrics();
                int pw = fm.stringWidth(txt) + 14;
                int ph = 22;
                int px = 8;
                int py = (getHeight() - ph) / 2;
                g2.setColor(APPLE_RED_BG);
                g2.fill(new RoundRectangle2D.Double(px, py, pw, ph, ph, ph));
                g2.setColor(APPLE_RED);
                g2.drawString(txt, px + 7, py + (ph - fm.getHeight()) / 2 + fm.getAscent());
            } else {
                g2.setFont(FONT_SMALL);
                g2.setColor(BORDER_HAIR);
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString("—", 14, (getHeight() - fm.getHeight()) / 2 + fm.getAscent());
            }
            g2.dispose();
        }
    }
}
