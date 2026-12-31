package com.markiva.ui;

import com.markiva.model.HeritageCategory;
import com.markiva.model.HeritageRegion;
import com.markiva.model.LearnerProgress;
import com.markiva.model.LearningClass;
import com.markiva.model.Lesson;
import com.markiva.model.Lesson.Flashcard;
import com.markiva.model.Lesson.LessonSection;
import com.markiva.model.QuizQuestion;
import com.markiva.model.SchoolSubject;
import com.markiva.service.AuthService;
import com.markiva.service.LearnerProcessor;
import com.markiva.service.LearningService;
import com.markiva.service.LearningService.QuizResult;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JProgressBar;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Main Swing desktop window for Markiva, a digital learning platform for global culture and heritage.
 */
public final class MarkivaFrame extends JFrame {
    private static final long serialVersionUID = 1L;
    private static final String ROOT_LOGIN = "root_login";
    private static final String ROOT_APP = "root_app";
    private static final String CARD_HOME = "home";
    private static final String CARD_EXPLORE = "explore";
    private static final String CARD_BOOKMARKS = "bookmarks";
    private static final String CARD_TEXTBOOK = "textbook";
    private static final String CARD_READER = "reader";
    private static final String CARD_QUIZ = "quiz";
    private static final String CARD_PROGRESS = "progress";

    private final transient LearningService service;

    private final CardLayout rootLayout = new CardLayout();
    private final JPanel rootCards = new JPanel(rootLayout);
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel contentCards = new JPanel(cardLayout);

    // Sidebar status labels
    private JLabel sidebarLearnerLabel;
    private JLabel sidebarEmailLabel;
    private JLabel sidebarClassLabel;
    private JLabel sidebarRankLabel;
    private JLabel sidebarXpLabel;

    // Navigation buttons
    private JButton navHomeBtn;
    private JButton navExploreBtn;
    private JButton navTextbookBtn;
    private JButton navQuizBtn;
    private JButton navBookmarksBtn;
    private JButton navProgressBtn;

    // Explore / Bookmarks controls
    private JLabel headerTitleLabel;
    private JPanel filterBarPanel;
    private JTextField searchField;
    private JComboBox<HeritageRegion> regionCombo;
    private JComboBox<HeritageCategory> categoryCombo;
    private JComboBox<SchoolSubject> subjectCombo;
    private JCheckBox myClassOnlyCheck;
    private JPanel lessonListContainer;
    private boolean showingBookmarksOnly = false;

    // Reader state
    private JPanel readerContainer;
    private transient Lesson currentLesson;

    // Quiz state
    private JPanel quizContainer;
    private String activeQuizLessonId;
    private transient List<QuizQuestion> activeQuizQuestions = new ArrayList<>();
    private int activeQuestionIndex = 0;
    private final transient List<Integer> selectedAnswers = new ArrayList<>();
    private boolean currentQuestionChecked = false;

    // Home, Bookmarks & Progress dashboard
    private JPanel homeContainer;
    private JPanel bookmarksContainer;
    private JPanel progressContainer;

    // Textbook helper
    private JPanel textbookResultsContainer;
    private JTextField textbookQueryField;
    private JLabel statusFeedbackLabel;

    public MarkivaFrame(LearningService service) {
        super("Markiva — Culture & Heritage Digital Learning Platform");
        this.service = service;
        applyWindowLogo();
        initializeUi();
        refreshSidebarStats();
        showHomeView();
        rootLayout.show(rootCards, service.getProgress().isLoggedIn() ? ROOT_APP : ROOT_LOGIN);
    }

    private void applyWindowLogo() {
        ImageIcon icon = loadScaledLogo(64);
        if (icon != null) {
            setIconImage(icon.getImage());
        }
    }

    private ImageIcon loadScaledLogo(int size) {
        File f = new File("resources/logo.png");
        if (!f.exists()) {
            f = new File("markiva/resources/logo.png");
        }
        if (!f.exists()) {
            return null;
        }
        ImageIcon raw = new ImageIcon(f.getAbsolutePath());
        Image scaled = raw.getImage().getScaledInstance(size, size, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }

    private void initializeUi() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1160, 760);
        setMinimumSize(new Dimension(920, 620));
        setLocationRelativeTo(null);
        getContentPane().setLayout(new BorderLayout());
        getContentPane().setBackground(Theme.PARCHMENT_BG);

        JPanel appShell = new JPanel(new BorderLayout());
        appShell.setBackground(Theme.PARCHMENT_BG);
        appShell.add(buildSidebar(), BorderLayout.WEST);

        JPanel mainShell = new JPanel(new BorderLayout());
        mainShell.setBackground(Theme.PARCHMENT_BG);
        mainShell.add(buildHeaderBar(), BorderLayout.NORTH);

        contentCards.setBackground(Theme.PARCHMENT_BG);
        contentCards.add(buildHomeCard(), CARD_HOME);
        contentCards.add(buildExploreCard(), CARD_EXPLORE);
        contentCards.add(buildBookmarksCard(), CARD_BOOKMARKS);
        contentCards.add(buildTextbookCard(), CARD_TEXTBOOK);
        contentCards.add(buildReaderCard(), CARD_READER);
        contentCards.add(buildQuizCard(), CARD_QUIZ);
        contentCards.add(buildProgressCard(), CARD_PROGRESS);

        mainShell.add(contentCards, BorderLayout.CENTER);
        statusFeedbackLabel = new JLabel("Ready — Markiva Offline Learning Platform");
        statusFeedbackLabel.setFont(Theme.FONT_SMALL);
        statusFeedbackLabel.setForeground(Theme.TEXT_MUTED);
        statusFeedbackLabel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Theme.BORDER_WARM),
                BorderFactory.createEmptyBorder(6, 18, 6, 18)
        ));
        statusFeedbackLabel.setOpaque(true);
        statusFeedbackLabel.setBackground(Color.WHITE);
        mainShell.add(statusFeedbackLabel, BorderLayout.SOUTH);
        appShell.add(mainShell, BorderLayout.CENTER);

        rootCards.add(buildLoginScreen(), ROOT_LOGIN);
        rootCards.add(appShell, ROOT_APP);
        add(rootCards, BorderLayout.CENTER);
    }

    private JPanel buildLoginScreen() {
        JPanel wrapper = new JPanel(new java.awt.GridBagLayout());
        wrapper.setBackground(Theme.INDIGO_DARK);

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Theme.CARD_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.GOLD, 2),
                BorderFactory.createEmptyBorder(28, 32, 28, 32)
        ));
        card.setPreferredSize(new Dimension(430, 510));

        JLabel brand = new JLabel("MARKIVA");
        brand.setFont(Theme.FONT_BRAND);
        brand.setForeground(Theme.TERRACOTTA);
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel title = new JLabel("Sign in to Indian Culture & Heritage");
        title.setFont(Theme.FONT_HEADING);
        title.setForeground(Theme.INDIGO_DARK);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("User login is required to access lessons and quizzes.");
        subtitle.setFont(Theme.FONT_SMALL);
        subtitle.setForeground(Theme.TEXT_MUTED);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField nameField = new JTextField(service.getProgress().getLearnerName().equals("Heritage Learner") ? "" : service.getProgress().getLearnerName());
        nameField.setFont(Theme.FONT_BODY);
        nameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        nameField.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField emailField = new JTextField(service.getProgress().getLearnerEmail());
        emailField.setFont(Theme.FONT_BODY);
        emailField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        emailField.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPasswordField passwordField = new JPasswordField();
        passwordField.setFont(Theme.FONT_BODY);
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        passwordField.setAlignmentX(Component.LEFT_ALIGNMENT);

        JComboBox<LearningClass> classCombo = new JComboBox<>(LearningClass.values());
        classCombo.setSelectedItem(service.getProgress().getLearningClass());
        classCombo.setFont(Theme.FONT_BODY);
        classCombo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        classCombo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel errorLabel = new JLabel(" ");
        errorLabel.setFont(Theme.FONT_SMALL);
        errorLabel.setForeground(Theme.TERRACOTTA);
        errorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton loginBtn = Theme.primaryButton("Login to Markiva");
        loginBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        loginBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        Runnable doLogin = () -> {
            AuthService.ValidationResult res = service.login(
                    nameField.getText(),
                    emailField.getText(),
                    new String(passwordField.getPassword()),
                    (LearningClass) classCombo.getSelectedItem()
            );
            if (!res.isValid()) {
                errorLabel.setText(res.getMessage());
                return;
            }
            errorLabel.setText(" ");
            passwordField.setText("");
            refreshSidebarStats();
            showHomeView();
            rootLayout.show(rootCards, ROOT_APP);
        };

        loginBtn.addActionListener(e -> doLogin.run());
        passwordField.addActionListener(e -> doLogin.run());

        card.add(brand);
        ImageIcon loginLogo = loadScaledLogo(68);
        if (loginLogo != null) {
            JLabel logoLbl = new JLabel(loginLogo);
            logoLbl.setAlignmentX(Component.LEFT_ALIGNMENT);
            card.add(Box.createVerticalStrut(6));
            card.add(logoLbl);
        }
        card.add(Box.createVerticalStrut(4));
        card.add(title);
        card.add(Box.createVerticalStrut(4));
        card.add(subtitle);
        card.add(Box.createVerticalStrut(18));
        card.add(fieldLabel("Full Name *"));
        card.add(Box.createVerticalStrut(4));
        card.add(nameField);
        card.add(Box.createVerticalStrut(12));
        card.add(fieldLabel("Email ID *"));
        card.add(Box.createVerticalStrut(4));
        card.add(emailField);
        card.add(Box.createVerticalStrut(12));
        card.add(fieldLabel("Password * (min 6 characters)"));
        card.add(Box.createVerticalStrut(4));
        card.add(passwordField);
        card.add(Box.createVerticalStrut(12));
        card.add(fieldLabel("Which Class Are You Learning? *"));
        card.add(Box.createVerticalStrut(4));
        card.add(classCombo);
        card.add(Box.createVerticalStrut(10));
        card.add(errorLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(loginBtn);

        wrapper.add(card);
        return wrapper;
    }

    private JLabel fieldLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(Theme.FONT_SMALL.deriveFont(Font.BOLD));
        lbl.setForeground(Theme.INDIGO_DARK);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    private JPanel buildSidebar() {
        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setPreferredSize(new Dimension(235, 0));
        sidebar.setBackground(Theme.INDIGO_DARK);
        sidebar.setBorder(BorderFactory.createEmptyBorder(22, 16, 20, 16));

        JPanel topBrand = new JPanel();
        topBrand.setLayout(new BoxLayout(topBrand, BoxLayout.Y_AXIS));
        topBrand.setOpaque(false);

        JLabel brand = new JLabel("MARKIVA");
        brand.setFont(Theme.FONT_BRAND);
        brand.setForeground(Theme.GOLD);
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);

        ImageIcon sideLogo = loadScaledLogo(58);
        if (sideLogo != null) {
            JLabel logoLabel = new JLabel(sideLogo);
            logoLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            topBrand.add(logoLabel);
            topBrand.add(Box.createVerticalStrut(6));
        }

        JLabel tagline = new JLabel("Indian Culture & Heritage");
        tagline.setFont(Theme.FONT_SMALL);
        tagline.setForeground(new Color(0xC8, 0xD0, 0xDC));
        tagline.setAlignmentX(Component.LEFT_ALIGNMENT);

        topBrand.add(brand);
        topBrand.add(Box.createVerticalStrut(4));
        topBrand.add(tagline);
        topBrand.add(Box.createVerticalStrut(28));

        navHomeBtn = createNavButton("Home", this::showHomeView);
        navExploreBtn = createNavButton("Search Page", () -> showExploreView(false));
        navTextbookBtn = createNavButton("Textbook Helper", this::showTextbookView);
        navQuizBtn = createNavButton("Quiz Arena", () -> startQuiz(null));
        navBookmarksBtn = createNavButton("Bookmarks", this::showBookmarksView);
        navProgressBtn = createNavButton("User Account", this::showProgressView);

        topBrand.add(navHomeBtn);
        topBrand.add(Box.createVerticalStrut(8));
        topBrand.add(navExploreBtn);
        topBrand.add(Box.createVerticalStrut(8));
        topBrand.add(navTextbookBtn);
        topBrand.add(Box.createVerticalStrut(8));
        topBrand.add(navQuizBtn);
        topBrand.add(Box.createVerticalStrut(8));
        topBrand.add(navBookmarksBtn);
        topBrand.add(Box.createVerticalStrut(8));
        topBrand.add(navProgressBtn);

        sidebar.add(topBrand, BorderLayout.NORTH);

        JPanel profileCard = new JPanel();
        profileCard.setLayout(new BoxLayout(profileCard, BoxLayout.Y_AXIS));
        profileCard.setBackground(Theme.INDIGO_MID);
        profileCard.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        sidebarLearnerLabel = new JLabel("Heritage Learner");
        sidebarLearnerLabel.setFont(Theme.FONT_SUBHEADING);
        sidebarLearnerLabel.setForeground(Color.WHITE);

        sidebarEmailLabel = new JLabel("");
        sidebarEmailLabel.setFont(Theme.FONT_SMALL);
        sidebarEmailLabel.setForeground(new Color(0xB8, 0xC2, 0xD0));

        sidebarClassLabel = new JLabel("");
        sidebarClassLabel.setFont(Theme.FONT_SMALL);
        sidebarClassLabel.setForeground(Theme.GOLD);

        sidebarRankLabel = new JLabel("Apprentice Traveler");
        sidebarRankLabel.setFont(Theme.FONT_SMALL);
        sidebarRankLabel.setForeground(new Color(0xD4, 0xDB, 0xE5));

        sidebarXpLabel = new JLabel("0 XP");
        sidebarXpLabel.setFont(Theme.FONT_BADGE);
        sidebarXpLabel.setForeground(Theme.GOLD);

        JLabel offlineBadge = Theme.badgeLabel("100% Offline Ready", Theme.OLIVE_SOFT, Theme.OLIVE_SUCCESS);
        offlineBadge.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton logoutBtn = Theme.secondaryButton("Sign Out");
        logoutBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        logoutBtn.addActionListener(e -> {
            service.logout();
            rootLayout.show(rootCards, ROOT_LOGIN);
        });

        profileCard.add(sidebarLearnerLabel);
        profileCard.add(Box.createVerticalStrut(2));
        profileCard.add(sidebarEmailLabel);
        profileCard.add(Box.createVerticalStrut(2));
        profileCard.add(sidebarClassLabel);
        profileCard.add(Box.createVerticalStrut(4));
        profileCard.add(sidebarRankLabel);
        profileCard.add(Box.createVerticalStrut(6));
        profileCard.add(sidebarXpLabel);
        profileCard.add(Box.createVerticalStrut(8));
        profileCard.add(offlineBadge);
        profileCard.add(Box.createVerticalStrut(10));
        profileCard.add(logoutBtn);

        sidebar.add(profileCard, BorderLayout.SOUTH);
        return sidebar;
    }

    private JButton createNavButton(String label, Runnable action) {
        JButton btn = new JButton(label);
        btn.setFont(Theme.FONT_SUBHEADING);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setBackground(Theme.INDIGO_DARK);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(9, 12, 9, 12));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addActionListener(e -> action.run());
        return btn;
    }

    private void highlightNavButton(JButton active) {
        JButton[] all = {navHomeBtn, navExploreBtn, navTextbookBtn, navQuizBtn, navBookmarksBtn, navProgressBtn};
        for (JButton b : all) {
            boolean isActive = b == active;
            b.setBackground(isActive ? Color.WHITE : Color.BLACK);
            b.setForeground(isActive ? Color.BLACK : Color.WHITE);
        }
    }

    private JPanel buildHeaderBar() {
        JPanel header = new JPanel(new BorderLayout(12, 10));
        header.setBackground(Theme.CARD_BG);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.BORDER_WARM),
                BorderFactory.createEmptyBorder(14, 22, 14, 22)
        ));

        JPanel topHeaderRow = new JPanel(new BorderLayout());
        topHeaderRow.setOpaque(false);

        headerTitleLabel = new JLabel("Explore Global Heritage");
        headerTitleLabel.setFont(Theme.FONT_TITLE);
        headerTitleLabel.setForeground(Theme.INDIGO_DARK);

        JButton helpBtn = Theme.secondaryButton("? Student Guide (Offline)");
        helpBtn.addActionListener(e -> JOptionPane.showMessageDialog(
                this,
                "Markiva works 100% offline—no internet needed!\n\n"
                        + "1. Explore Lessons: Filter by Region, Topic, School Subject, or My Class.\n"
                        + "2. Textbook Helper: Search any textbook chapter or topic for simple explanations & exam tips.\n"
                        + "3. Visual Diagrams & Flashcards: Open any lesson to view diagrams and flip study cards.\n"
                        + "4. Quiz Arena: Test your knowledge and earn XP.\n"
                        + "5. Saved Progress: Your bookmarks, XP, and scores are saved automatically on this device.",
                "Markiva Offline Student Guide",
                JOptionPane.INFORMATION_MESSAGE
        ));

        topHeaderRow.add(headerTitleLabel, BorderLayout.WEST);
        topHeaderRow.add(helpBtn, BorderLayout.EAST);
        header.add(topHeaderRow, BorderLayout.NORTH);

        filterBarPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        filterBarPanel.setOpaque(false);

        searchField = new JTextField(22);
        searchField.setFont(Theme.FONT_BODY);
        searchField.setToolTipText("Search by title, region, origin, or keyword");
        searchField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                refreshLessonList();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                refreshLessonList();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                refreshLessonList();
            }
        });

        regionCombo = new JComboBox<>(HeritageRegion.values());
        regionCombo.setFont(Theme.FONT_BODY);
        regionCombo.addActionListener(e -> refreshLessonList());

        categoryCombo = new JComboBox<>(HeritageCategory.values());
        categoryCombo.setFont(Theme.FONT_BODY);
        categoryCombo.addActionListener(e -> refreshLessonList());

        subjectCombo = new JComboBox<>(SchoolSubject.values());
        subjectCombo.setFont(Theme.FONT_BODY);
        subjectCombo.addActionListener(e -> refreshLessonList());

        myClassOnlyCheck = new JCheckBox("My Class Only");
        myClassOnlyCheck.setFont(Theme.FONT_SMALL);
        myClassOnlyCheck.setOpaque(false);
        myClassOnlyCheck.addActionListener(e -> refreshLessonList());

        JButton clearBtn = Theme.secondaryButton("Reset");
        clearBtn.addActionListener(e -> {
            searchField.setText("");
            regionCombo.setSelectedItem(HeritageRegion.ALL);
            categoryCombo.setSelectedItem(HeritageCategory.ALL);
            subjectCombo.setSelectedItem(SchoolSubject.ALL);
            myClassOnlyCheck.setSelected(false);
        });

        filterBarPanel.add(new JLabel("Search:"));
        filterBarPanel.add(searchField);
        filterBarPanel.add(new JLabel("Region:"));
        filterBarPanel.add(regionCombo);
        filterBarPanel.add(new JLabel("Topic:"));
        filterBarPanel.add(categoryCombo);
        filterBarPanel.add(new JLabel("School Subject:"));
        filterBarPanel.add(subjectCombo);
        filterBarPanel.add(myClassOnlyCheck);
        filterBarPanel.add(clearBtn);

        header.add(filterBarPanel, BorderLayout.CENTER);
        return header;
    }

    private JPanel buildHomeCard() {
        homeContainer = new JPanel();
        homeContainer.setLayout(new BoxLayout(homeContainer, BoxLayout.Y_AXIS));
        homeContainer.setBackground(Theme.PARCHMENT_BG);
        homeContainer.setBorder(BorderFactory.createEmptyBorder(20, 24, 24, 24));

        JScrollPane scrollPane = new JScrollPane(homeContainer);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(Theme.PARCHMENT_BG);
        wrapper.add(scrollPane, BorderLayout.CENTER);
        return wrapper;
    }

    private void showHomeView() {
        headerTitleLabel.setText("Markiva Home");
        filterBarPanel.setVisible(false);
        highlightNavButton(navHomeBtn);

        homeContainer.removeAll();
        LearnerProgress p = service.getProgress();

        JPanel hero = new JPanel();
        hero.setLayout(new BoxLayout(hero, BoxLayout.Y_AXIS));
        hero.setBackground(Theme.CARD_BG);
        hero.setBorder(Theme.cardBorder());
        hero.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel welcome = new JLabel("Markiva — Explore Indian Heritage • Works Offline");
        welcome.setFont(Theme.FONT_TITLE);
        welcome.setForeground(Color.BLACK);

        JLabel sub = new JLabel(p.getLearnerName() + "  •  " + p.getLearningClass().getDisplayName());
        sub.setFont(Theme.FONT_BODY);
        sub.setForeground(Theme.TEXT_MUTED);

        JLabel easyExplain = new JLabel(
                "<html><b>Culture</b> is how we live (food, festivals, dance, art). <b>Heritage</b> is the special buildings, stories, and skills passed down from our elders.</html>");
        easyExplain.setFont(Theme.FONT_BODY);
        easyExplain.setForeground(Color.BLACK);

        JPanel quickRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        quickRow.setOpaque(false);
        JButton scanBtn = Theme.primaryButton("Scan Heritage Bookmark");
        scanBtn.addActionListener(e -> JOptionPane.showMessageDialog(
                this,
                "Scan any physical bookmark to uncover its history and origin (works offline with saved cards).\nOpen any lesson from Search or Bookmarks to view its visual cards!",
                "Scan Heritage Bookmark",
                JOptionPane.INFORMATION_MESSAGE
        ));
        JButton go60sQuiz = Theme.secondaryButton("60s Quiz (+20 XP)");
        go60sQuiz.addActionListener(e -> startQuiz(null));
        JButton goHistoryNotes = Theme.secondaryButton("History Notes");
        goHistoryNotes.addActionListener(e -> showTextbookView());
        JButton goBookmarks = Theme.secondaryButton("Bookmarks");
        goBookmarks.addActionListener(e -> showBookmarksView());
        quickRow.add(scanBtn);
        quickRow.add(go60sQuiz);
        quickRow.add(goHistoryNotes);
        quickRow.add(goBookmarks);

        hero.add(welcome);
        hero.add(Box.createVerticalStrut(6));
        hero.add(sub);
        hero.add(Box.createVerticalStrut(8));
        hero.add(easyExplain);
        hero.add(Box.createVerticalStrut(14));
        hero.add(quickRow);

        JPanel statsGrid = new JPanel(new GridLayout(1, 3, 14, 0));
        statsGrid.setOpaque(false);
        statsGrid.setAlignmentX(Component.LEFT_ALIGNMENT);
        statsGrid.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
        statsGrid.add(createStatCard("Lessons Completed", p.getCompletedLessonIds().size() + " / " + service.getAllLessons().size()));
        statsGrid.add(createStatCard("Saved Bookmarks", String.valueOf(p.getBookmarkedLessonIds().size())));
        statsGrid.add(createStatCard("Total XP", p.getTotalXp() + " XP"));

        JLabel recTitle = new JLabel("Recommended for Your Class (" + p.getLearningClass().getDisplayName() + ")");
        recTitle.setFont(Theme.FONT_HEADING);
        recTitle.setForeground(Color.BLACK);
        recTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        homeContainer.add(hero);
        homeContainer.add(Box.createVerticalStrut(14));
        homeContainer.add(statsGrid);
        homeContainer.add(Box.createVerticalStrut(16));
        homeContainer.add(recTitle);
        homeContainer.add(Box.createVerticalStrut(10));

        List<Lesson> classLessons = service.searchLessons("", HeritageRegion.ALL, HeritageCategory.ALL, SchoolSubject.ALL, false, true);
        for (Lesson lesson : classLessons) {
            homeContainer.add(createLessonCard(lesson));
            homeContainer.add(Box.createVerticalStrut(12));
        }

        homeContainer.revalidate();
        homeContainer.repaint();
        cardLayout.show(contentCards, CARD_HOME);
    }

    private JPanel buildBookmarksCard() {
        bookmarksContainer = new JPanel();
        bookmarksContainer.setLayout(new BoxLayout(bookmarksContainer, BoxLayout.Y_AXIS));
        bookmarksContainer.setBackground(Theme.PARCHMENT_BG);
        bookmarksContainer.setBorder(BorderFactory.createEmptyBorder(18, 22, 22, 22));

        JScrollPane scrollPane = new JScrollPane(bookmarksContainer);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(Theme.PARCHMENT_BG);
        wrapper.add(scrollPane, BorderLayout.CENTER);
        return wrapper;
    }

    private void showBookmarksView() {
        headerTitleLabel.setText("Starred Bookmarks");
        filterBarPanel.setVisible(false);
        highlightNavButton(navBookmarksBtn);

        bookmarksContainer.removeAll();
        List<Lesson> starred = service.searchLessons("", HeritageRegion.ALL, HeritageCategory.ALL, SchoolSubject.ALL, true, false);

        JLabel countLbl = new JLabel("★ " + starred.size() + " Starred Bookmark" + (starred.size() == 1 ? "" : "s"));
        countLbl.setFont(Theme.FONT_SUBHEADING);
        countLbl.setForeground(Color.BLACK);
        countLbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        bookmarksContainer.add(countLbl);
        bookmarksContainer.add(Box.createVerticalStrut(10));

        if (starred.isEmpty()) {
            JPanel emptyPanel = new JPanel(new BorderLayout());
            emptyPanel.setBackground(Theme.CARD_BG);
            emptyPanel.setBorder(Theme.cardBorder());
            emptyPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
            JLabel msg = new JLabel("No starred bookmarks yet. Click ☆ Star on any lesson to store it here.");
            msg.setFont(Theme.FONT_BODY);
            msg.setForeground(Theme.TEXT_MUTED);
            emptyPanel.add(msg, BorderLayout.CENTER);
            bookmarksContainer.add(emptyPanel);
        } else {
            for (Lesson lesson : starred) {
                bookmarksContainer.add(createLessonCard(lesson));
                bookmarksContainer.add(Box.createVerticalStrut(12));
            }
        }
        bookmarksContainer.revalidate();
        bookmarksContainer.repaint();
        cardLayout.show(contentCards, CARD_BOOKMARKS);
    }

    private JPanel buildExploreCard() {
        lessonListContainer = new JPanel();
        lessonListContainer.setLayout(new BoxLayout(lessonListContainer, BoxLayout.Y_AXIS));
        lessonListContainer.setBackground(Theme.PARCHMENT_BG);
        lessonListContainer.setBorder(BorderFactory.createEmptyBorder(18, 22, 22, 22));

        JScrollPane scrollPane = new JScrollPane(lessonListContainer);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(Theme.PARCHMENT_BG);
        wrapper.add(scrollPane, BorderLayout.CENTER);
        return wrapper;
    }

    private JPanel buildReaderCard() {
        readerContainer = new JPanel();
        readerContainer.setLayout(new BoxLayout(readerContainer, BoxLayout.Y_AXIS));
        readerContainer.setBackground(Theme.PARCHMENT_BG);
        readerContainer.setBorder(BorderFactory.createEmptyBorder(18, 28, 28, 28));

        JScrollPane scrollPane = new JScrollPane(readerContainer);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(Theme.PARCHMENT_BG);
        wrapper.add(scrollPane, BorderLayout.CENTER);
        return wrapper;
    }

    private JPanel buildQuizCard() {
        quizContainer = new JPanel();
        quizContainer.setLayout(new BoxLayout(quizContainer, BoxLayout.Y_AXIS));
        quizContainer.setBackground(Theme.PARCHMENT_BG);
        quizContainer.setBorder(BorderFactory.createEmptyBorder(20, 28, 28, 28));

        JScrollPane scrollPane = new JScrollPane(quizContainer);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(Theme.PARCHMENT_BG);
        wrapper.add(scrollPane, BorderLayout.CENTER);
        return wrapper;
    }

    private JPanel buildProgressCard() {
        progressContainer = new JPanel();
        progressContainer.setLayout(new BoxLayout(progressContainer, BoxLayout.Y_AXIS));
        progressContainer.setBackground(Theme.PARCHMENT_BG);
        progressContainer.setBorder(BorderFactory.createEmptyBorder(20, 28, 28, 28));

        JScrollPane scrollPane = new JScrollPane(progressContainer);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(Theme.PARCHMENT_BG);
        wrapper.add(scrollPane, BorderLayout.CENTER);
        return wrapper;
    }

    private void showExploreView(boolean bookmarksOnly) {
        this.showingBookmarksOnly = bookmarksOnly;
        headerTitleLabel.setText(bookmarksOnly ? "Saved Bookmarks" : "Search Any Topic to Learn");
        filterBarPanel.setVisible(!bookmarksOnly);
        highlightNavButton(bookmarksOnly ? navBookmarksBtn : navExploreBtn);
        refreshLessonList();
        cardLayout.show(contentCards, CARD_EXPLORE);
        if (!bookmarksOnly && searchField != null) {
            searchField.requestFocusInWindow();
        }
    }

    private void refreshLessonList() {
        lessonListContainer.removeAll();
        String query = searchField.getText();
        HeritageRegion region = (HeritageRegion) regionCombo.getSelectedItem();
        HeritageCategory category = (HeritageCategory) categoryCombo.getSelectedItem();
        SchoolSubject subject = (SchoolSubject) subjectCombo.getSelectedItem();
        boolean myClassOnly = myClassOnlyCheck.isSelected();
        LearningClass activeClass = service.getProgress().getLearningClass();

        JPanel classBanner = new JPanel(new BorderLayout());
        classBanner.setBackground(Theme.SANDSTONE_BG);
        classBanner.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.GOLD, 1),
                BorderFactory.createEmptyBorder(10, 14, 10, 14)
        ));
        classBanner.setMaximumSize(new Dimension(Integer.MAX_VALUE, 54));
        JLabel bannerText = new JLabel(
                "Tailored for " + activeClass.getDisplayName() + " — " + activeClass.getFocusNote());
        bannerText.setFont(Theme.FONT_SMALL.deriveFont(Font.BOLD));
        bannerText.setForeground(Theme.INDIGO_DARK);
        classBanner.add(bannerText, BorderLayout.CENTER);
        lessonListContainer.add(classBanner);
        lessonListContainer.add(Box.createVerticalStrut(12));

        List<Lesson> lessons = service.searchLessons(query, region, category, subject, showingBookmarksOnly, myClassOnly);
        JLabel countLabel = new JLabel(
                "Showing " + lessons.size() + (lessons.size() == 1 ? " topic" : " topics"));
        countLabel.setFont(Theme.FONT_SMALL.deriveFont(Font.BOLD));
        countLabel.setForeground(Theme.TEXT_MUTED);
        countLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        lessonListContainer.add(countLabel);
        lessonListContainer.add(Box.createVerticalStrut(8));

        if (lessons.isEmpty()) {
            JPanel emptyPanel = new JPanel(new BorderLayout());
            emptyPanel.setBackground(Theme.CARD_BG);
            emptyPanel.setBorder(Theme.cardBorder());
            emptyPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 110));
            JLabel msg = new JLabel(
                    showingBookmarksOnly
                            ? "No bookmarked lessons match your current filters. Bookmark lessons while exploring!"
                            : "No heritage lessons match your search. Try resetting the filters.");
            msg.setFont(Theme.FONT_BODY);
            msg.setForeground(Theme.TEXT_MUTED);
            emptyPanel.add(msg, BorderLayout.CENTER);
            lessonListContainer.add(emptyPanel);
        } else {
            for (Lesson lesson : lessons) {
                lessonListContainer.add(createLessonCard(lesson));
                lessonListContainer.add(Box.createVerticalStrut(14));
            }
        }
        lessonListContainer.revalidate();
        lessonListContainer.repaint();
    }

    private JPanel createLessonCard(Lesson lesson) {
        LearnerProgress progress = service.getProgress();
        boolean completed = progress.isCompleted(lesson.getId());
        boolean bookmarked = progress.isBookmarked(lesson.getId());

        JPanel card = new JPanel(new BorderLayout(12, 10));
        card.setBackground(Theme.CARD_BG);
        card.setBorder(Theme.cardBorder());
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 185));

        JPanel topBadges = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        topBadges.setOpaque(false);
        topBadges.add(Theme.badgeLabel(lesson.getRegion().getDisplayName(), Theme.SANDSTONE_BG, Color.BLACK));
        topBadges.add(Theme.badgeLabel(lesson.getSchoolSubject().getDisplayName(), Color.WHITE, Color.BLACK));
        topBadges.add(Theme.badgeLabel(lesson.getCategory().getDisplayName(), Theme.PARCHMENT_BG, Color.BLACK));
        topBadges.add(Theme.badgeLabel(lesson.getEstimatedMinutes() + " min read", Color.WHITE, Theme.TEXT_MUTED));
        if (lesson.getRecommendedClass() == progress.getLearningClass()) {
            topBadges.add(Theme.badgeLabel("Recommended for Your Class", Color.BLACK, Color.WHITE));
        }
        if (completed) {
            topBadges.add(Theme.badgeLabel("Completed", Theme.OLIVE_SOFT, Theme.OLIVE_SUCCESS));
        }

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setOpaque(false);

        JLabel title = new JLabel(lesson.getTitle());
        title.setFont(Theme.FONT_HEADING);
        title.setForeground(Theme.INDIGO_DARK);

        JLabel meta = new JLabel(lesson.getOrigin() + "  •  " + lesson.getEra());
        meta.setFont(Theme.FONT_SMALL);
        meta.setForeground(Theme.TEXT_MUTED);

        JTextArea summary = new JTextArea(lesson.getSummary());
        summary.setFont(Theme.FONT_BODY);
        summary.setForeground(Theme.TEXT_PRIMARY);
        summary.setLineWrap(true);
        summary.setWrapStyleWord(true);
        summary.setEditable(false);
        summary.setOpaque(false);

        body.add(title);
        body.add(Box.createVerticalStrut(3));
        body.add(meta);
        body.add(Box.createVerticalStrut(8));
        body.add(summary);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        actions.setOpaque(false);

        JButton bookmarkBtn = Theme.secondaryButton(bookmarked ? "★ Starred" : "☆ Star");
        bookmarkBtn.addActionListener(e -> {
            boolean nowSaved = service.toggleBookmark(lesson.getId());
            setStatus(nowSaved ? "★ Starred '" + lesson.getTitle() + "' in Bookmarks." : "☆ Removed from Bookmarks.");
            refreshLessonList();
        });

        JButton openBtn = Theme.primaryButton("Open Lesson");
        openBtn.addActionListener(e -> openLessonReader(lesson));

        actions.add(bookmarkBtn);
        actions.add(openBtn);

        card.add(topBadges, BorderLayout.NORTH);
        card.add(body, BorderLayout.CENTER);
        card.add(actions, BorderLayout.SOUTH);
        return card;
    }

    private void openLessonReader(Lesson lesson) {
        this.currentLesson = lesson;
        headerTitleLabel.setText(lesson.getTitle());
        filterBarPanel.setVisible(false);

        readerContainer.removeAll();

        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        topBar.setOpaque(false);
        topBar.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton backBtn = Theme.secondaryButton("← Back to Lessons");
        backBtn.addActionListener(e -> showExploreView(showingBookmarksOnly));

        boolean bookmarked = service.getProgress().isBookmarked(lesson.getId());
        JButton bookmarkBtn = Theme.secondaryButton(bookmarked ? "★ Starred" : "☆ Star");
        bookmarkBtn.addActionListener(e -> {
            service.toggleBookmark(lesson.getId());
            openLessonReader(lesson);
        });

        boolean completed = service.getProgress().isCompleted(lesson.getId());
        JButton completeBtn = Theme.primaryButton(completed ? "Completed (+50 XP Earned)" : "Mark Complete (+50 XP)");
        completeBtn.setEnabled(!completed);
        completeBtn.addActionListener(e -> {
            service.markLessonCompleted(lesson.getId());
            refreshSidebarStats();
            setStatus("Completed '" + lesson.getTitle() + "' (+50 XP)!");
            openLessonReader(lesson);
        });

        JButton quizBtn = Theme.secondaryButton("Take Lesson Quiz");
        quizBtn.addActionListener(e -> startQuiz(lesson.getId()));

        topBar.add(backBtn);
        topBar.add(bookmarkBtn);
        topBar.add(completeBtn);
        topBar.add(quizBtn);
        readerContainer.add(topBar);
        readerContainer.add(Box.createVerticalStrut(16));

        JPanel articleCard = new JPanel();
        articleCard.setLayout(new BoxLayout(articleCard, BoxLayout.Y_AXIS));
        articleCard.setBackground(Theme.CARD_BG);
        articleCard.setBorder(Theme.cardBorder());
        articleCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel(lesson.getSubtitle());
        subtitle.setFont(Theme.FONT_HEADING);
        subtitle.setForeground(Theme.TERRACOTTA);

        JLabel meta = new JLabel(
                lesson.getRegion().getDisplayName() + "  •  "
                        + lesson.getCategory().getDisplayName() + "  •  "
                        + lesson.getOrigin() + " (" + lesson.getEra() + ")");
        meta.setFont(Theme.FONT_SMALL);
        meta.setForeground(Theme.TEXT_MUTED);

        articleCard.add(subtitle);
        articleCard.add(Box.createVerticalStrut(4));
        articleCard.add(meta);
        articleCard.add(Box.createVerticalStrut(8));
        JLabel simpleWords = new JLabel("<html><b>In Simple Words:</b> " + lesson.getSummary() + "</html>");
        simpleWords.setFont(Theme.FONT_BODY);
        simpleWords.setForeground(Color.BLACK);
        articleCard.add(simpleWords);
        articleCard.add(Box.createVerticalStrut(12));
        articleCard.add(buildTextbookCompanionBox(lesson));
        articleCard.add(Box.createVerticalStrut(12));

        JPanel pictureGallery = new JPanel(new GridLayout(2, 2, 10, 10));
        pictureGallery.setOpaque(false);
        pictureGallery.setAlignmentX(Component.LEFT_ALIGNMENT);
        pictureGallery.setMaximumSize(new Dimension(Integer.MAX_VALUE, 365));
        pictureGallery.add(new VisualDiagramPanel(lesson, 0));
        pictureGallery.add(new VisualDiagramPanel(lesson, 1));
        pictureGallery.add(new VisualDiagramPanel(lesson, 2));
        pictureGallery.add(new VisualDiagramPanel(lesson, 3));

        articleCard.add(pictureGallery);
        articleCard.add(Box.createVerticalStrut(14));
        articleCard.add(buildFlashcardDeck(lesson));
        articleCard.add(Box.createVerticalStrut(14));

        int partNum = 1;
        for (LessonSection section : lesson.getSections()) {
            JLabel secHeading = new JLabel("Part " + partNum++ + ": " + section.getHeading());
            secHeading.setFont(Theme.FONT_HEADING);
            secHeading.setForeground(Theme.INDIGO_DARK);

            JTextArea secBody = new JTextArea(section.getBody());
            secBody.setFont(Theme.FONT_BODY);
            secBody.setForeground(Theme.TEXT_PRIMARY);
            secBody.setLineWrap(true);
            secBody.setWrapStyleWord(true);
            secBody.setEditable(false);
            secBody.setOpaque(false);

            articleCard.add(secHeading);
            articleCard.add(Box.createVerticalStrut(6));
            articleCard.add(secBody);
            articleCard.add(Box.createVerticalStrut(14));
        }

        JPanel factsBox = new JPanel();
        factsBox.setLayout(new BoxLayout(factsBox, BoxLayout.Y_AXIS));
        factsBox.setBackground(Theme.PARCHMENT_BG);
        factsBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.GOLD, 1),
                BorderFactory.createEmptyBorder(12, 14, 12, 14)
        ));
        factsBox.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel factsTitle = new JLabel("Key Heritage Facts");
        factsTitle.setFont(Theme.FONT_SUBHEADING);
        factsTitle.setForeground(Theme.INDIGO_DARK);
        factsBox.add(factsTitle);
        factsBox.add(Box.createVerticalStrut(6));

        for (String fact : lesson.getKeyFacts()) {
            JLabel factLabel = new JLabel("• " + fact);
            factLabel.setFont(Theme.FONT_BODY);
            factLabel.setForeground(Theme.TEXT_PRIMARY);
            factsBox.add(factLabel);
            factsBox.add(Box.createVerticalStrut(4));
        }

        articleCard.add(factsBox);
        readerContainer.add(articleCard);
        readerContainer.revalidate();
        readerContainer.repaint();

        cardLayout.show(contentCards, CARD_READER);
    }

    private JPanel buildTextbookCompanionBox(Lesson lesson) {
        JPanel box = new JPanel();
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.setBackground(Theme.PARCHMENT_BG);
        box.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 1),
                BorderFactory.createEmptyBorder(12, 14, 12, 14)
        ));
        box.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel chapter = new JLabel("Textbook Companion: " + lesson.getTextbookChapter());
        chapter.setFont(Theme.FONT_SUBHEADING);
        chapter.setForeground(Theme.INDIGO_DARK);

        JTextArea expl = new JTextArea(lesson.getTextbookExplanation());
        expl.setFont(Theme.FONT_BODY);
        expl.setForeground(Theme.TEXT_PRIMARY);
        expl.setLineWrap(true);
        expl.setWrapStyleWord(true);
        expl.setEditable(false);
        expl.setOpaque(false);

        box.add(chapter);
        box.add(Box.createVerticalStrut(6));
        box.add(expl);
        box.add(Box.createVerticalStrut(6));
        for (String tip : lesson.getExamTakeaways()) {
            JLabel t = new JLabel("✓ Exam Tip: " + tip);
            t.setFont(Theme.FONT_SMALL.deriveFont(Font.BOLD));
            t.setForeground(Theme.OLIVE_SUCCESS);
            box.add(t);
        }
        return box;
    }

    private JPanel buildTextbookCard() {
        JPanel wrapper = new JPanel(new BorderLayout(0, 12));
        wrapper.setBackground(Theme.PARCHMENT_BG);
        wrapper.setBorder(BorderFactory.createEmptyBorder(18, 22, 22, 22));

        JPanel searchPanel = new JPanel();
        searchPanel.setLayout(new BoxLayout(searchPanel, BoxLayout.Y_AXIS));
        searchPanel.setBackground(Theme.CARD_BG);
        searchPanel.setBorder(Theme.cardBorder());

        JLabel prompt = new JLabel("Type any textbook topic or chapter keyword (e.g. water table, place value, symmetry, polymer, fermentation):");
        prompt.setFont(Theme.FONT_SUBHEADING);
        prompt.setForeground(Theme.INDIGO_DARK);

        JPanel inputRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        inputRow.setOpaque(false);
        textbookQueryField = new JTextField(28);
        textbookQueryField.setFont(Theme.FONT_BODY);
        textbookQueryField.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { refreshTextbookResults(); }
            @Override public void removeUpdate(DocumentEvent e) { refreshTextbookResults(); }
            @Override public void changedUpdate(DocumentEvent e) { refreshTextbookResults(); }
        });

        String[] quickTopics = {"Water Table", "Place Value", "Symmetry", "Polymers", "Fermentation", "Oral History"};
        inputRow.add(textbookQueryField);
        for (String qt : quickTopics) {
            JButton chip = Theme.secondaryButton(qt);
            chip.addActionListener(e -> textbookQueryField.setText(qt));
            inputRow.add(chip);
        }

        searchPanel.add(prompt);
        searchPanel.add(Box.createVerticalStrut(6));
        searchPanel.add(inputRow);

        textbookResultsContainer = new JPanel();
        textbookResultsContainer.setLayout(new BoxLayout(textbookResultsContainer, BoxLayout.Y_AXIS));
        textbookResultsContainer.setBackground(Theme.PARCHMENT_BG);

        JScrollPane scroll = new JScrollPane(textbookResultsContainer);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        wrapper.add(searchPanel, BorderLayout.NORTH);
        wrapper.add(scroll, BorderLayout.CENTER);
        return wrapper;
    }

    private void showTextbookView() {
        headerTitleLabel.setText("Textbook Topic Helper");
        filterBarPanel.setVisible(false);
        highlightNavButton(navTextbookBtn);
        refreshTextbookResults();
        cardLayout.show(contentCards, CARD_TEXTBOOK);
    }

    private void refreshTextbookResults() {
        textbookResultsContainer.removeAll();
        String q = textbookQueryField == null ? "" : textbookQueryField.getText();
        List<Lesson> matches = service.searchLessons(q, HeritageRegion.ALL, HeritageCategory.ALL, SchoolSubject.ALL, false, false);

        if (matches.isEmpty()) {
            JLabel empty = new JLabel("No textbook topics matched '" + q + "'. Try keywords like 'symmetry', 'water', 'place value', or 'polymer'.");
            empty.setFont(Theme.FONT_BODY);
            empty.setForeground(Theme.TEXT_MUTED);
            textbookResultsContainer.add(empty);
        } else {
            for (Lesson lesson : matches) {
                JPanel card = new JPanel(new BorderLayout(8, 8));
                card.setBackground(Theme.CARD_BG);
                card.setBorder(Theme.cardBorder());
                card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 210));

                JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
                top.setOpaque(false);
                top.add(Theme.badgeLabel(lesson.getSchoolSubject().getDisplayName(), Color.WHITE, Color.BLACK));
                top.add(Theme.badgeLabel(lesson.getTextbookChapter(), Theme.SANDSTONE_BG, Color.BLACK));

                JTextArea expl = new JTextArea(lesson.getTextbookExplanation());
                expl.setFont(Theme.FONT_BODY);
                expl.setForeground(Theme.TEXT_PRIMARY);
                expl.setLineWrap(true);
                expl.setWrapStyleWord(true);
                expl.setEditable(false);
                expl.setOpaque(false);

                JPanel bottom = new JPanel(new BorderLayout());
                bottom.setOpaque(false);
                JLabel tip = new JLabel("Exam Tip: " + String.join("  |  ", lesson.getExamTakeaways()));
                tip.setFont(Theme.FONT_SMALL);
                tip.setForeground(Theme.OLIVE_SUCCESS);
                JButton openBtn = Theme.primaryButton("Open Visual Lesson & Flashcards");
                openBtn.addActionListener(e -> openLessonReader(lesson));
                bottom.add(tip, BorderLayout.CENTER);
                bottom.add(openBtn, BorderLayout.EAST);

                card.add(top, BorderLayout.NORTH);
                card.add(expl, BorderLayout.CENTER);
                card.add(bottom, BorderLayout.SOUTH);
                textbookResultsContainer.add(card);
                textbookResultsContainer.add(Box.createVerticalStrut(12));
            }
        }
        textbookResultsContainer.revalidate();
        textbookResultsContainer.repaint();
    }

    private JPanel buildFlashcardDeck(Lesson lesson) {
        List<Flashcard> cards = lesson.getFlashcards();
        JPanel deck = new JPanel(new BorderLayout(10, 8));
        deck.setBackground(Theme.SANDSTONE_BG);
        deck.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER_WARM, 1),
                BorderFactory.createEmptyBorder(12, 14, 12, 14)
        ));
        deck.setAlignmentX(Component.LEFT_ALIGNMENT);
        deck.setMaximumSize(new Dimension(Integer.MAX_VALUE, 145));

        if (cards.isEmpty()) {
            return deck;
        }

        final int[] idx = {0};
        final boolean[] flipped = {false};

        JLabel title = new JLabel("Interactive School Flashcards (" + lesson.getSchoolSubject().getDisplayName() + ")");
        title.setFont(Theme.FONT_SMALL.deriveFont(Font.BOLD));
        title.setForeground(Theme.INDIGO_DARK);

        JTextArea cardText = new JTextArea(cards.get(0).getFront());
        cardText.setFont(Theme.FONT_HEADING);
        cardText.setForeground(Theme.TERRACOTTA);
        cardText.setLineWrap(true);
        cardText.setWrapStyleWord(true);
        cardText.setEditable(false);
        cardText.setOpaque(false);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        controls.setOpaque(false);
        JLabel counter = new JLabel("1 / " + cards.size());
        counter.setFont(Theme.FONT_SMALL);

        JButton flipBtn = Theme.primaryButton("Flip Card");
        JButton nextBtn = Theme.secondaryButton("Next →");

        Runnable refreshCard = () -> {
            Flashcard c = cards.get(idx[0]);
            cardText.setText(flipped[0] ? c.getBack() : c.getFront());
            cardText.setFont(flipped[0] ? Theme.FONT_BODY : Theme.FONT_HEADING);
            cardText.setForeground(flipped[0] ? Theme.TEXT_PRIMARY : Theme.TERRACOTTA);
            counter.setText((idx[0] + 1) + " / " + cards.size());
        };

        flipBtn.addActionListener(e -> {
            flipped[0] = !flipped[0];
            refreshCard.run();
        });
        nextBtn.addActionListener(e -> {
            idx[0] = (idx[0] + 1) % cards.size();
            flipped[0] = false;
            refreshCard.run();
        });

        controls.add(counter);
        controls.add(flipBtn);
        controls.add(nextBtn);

        deck.add(title, BorderLayout.NORTH);
        deck.add(cardText, BorderLayout.CENTER);
        deck.add(controls, BorderLayout.SOUTH);
        return deck;
    }

    private void startQuiz(String lessonId) {
        this.activeQuizLessonId = lessonId;
        this.activeQuizQuestions = service.getQuestionsForLesson(lessonId);
        this.activeQuestionIndex = 0;
        this.selectedAnswers.clear();
        this.currentQuestionChecked = false;

        headerTitleLabel.setText(lessonId == null ? "Global Heritage Quiz Arena" : "Lesson Knowledge Check");
        filterBarPanel.setVisible(false);
        highlightNavButton(navQuizBtn);

        renderActiveQuizQuestion();
        cardLayout.show(contentCards, CARD_QUIZ);
    }

    private void renderActiveQuizQuestion() {
        quizContainer.removeAll();

        if (activeQuizQuestions.isEmpty()) {
            JLabel empty = new JLabel("No quiz questions available for this selection.");
            empty.setFont(Theme.FONT_BODY);
            quizContainer.add(empty);
            quizContainer.revalidate();
            quizContainer.repaint();
            return;
        }

        if (activeQuestionIndex >= activeQuizQuestions.size()) {
            renderQuizSummary();
            return;
        }

        QuizQuestion q = activeQuizQuestions.get(activeQuestionIndex);

        JPanel quizBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        quizBar.setOpaque(false);
        quizBar.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel counter = Theme.badgeLabel(
                "Question " + (activeQuestionIndex + 1) + " of " + activeQuizQuestions.size(),
                Theme.SANDSTONE_BG,
                Theme.INDIGO_DARK);
        quizBar.add(counter);

        if (activeQuizLessonId != null) {
            JButton allBtn = Theme.secondaryButton("Switch to Full 16-Question Quiz");
            allBtn.addActionListener(e -> startQuiz(null));
            quizBar.add(allBtn);
        }

        quizContainer.add(quizBar);
        quizContainer.add(Box.createVerticalStrut(14));

        JPanel qCard = new JPanel();
        qCard.setLayout(new BoxLayout(qCard, BoxLayout.Y_AXIS));
        qCard.setBackground(Theme.CARD_BG);
        qCard.setBorder(Theme.cardBorder());
        qCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextArea promptArea = new JTextArea(q.getPrompt());
        promptArea.setFont(Theme.FONT_HEADING);
        promptArea.setForeground(Theme.INDIGO_DARK);
        promptArea.setLineWrap(true);
        promptArea.setWrapStyleWord(true);
        promptArea.setEditable(false);
        promptArea.setOpaque(false);
        qCard.add(promptArea);
        qCard.add(Box.createVerticalStrut(14));

        ButtonGroup group = new ButtonGroup();
        List<JRadioButton> optionButtons = new ArrayList<>();
        for (int i = 0; i < q.getOptions().size(); i++) {
            JRadioButton rb = new JRadioButton(q.getOptions().get(i));
            rb.setFont(Theme.FONT_BODY);
            rb.setBackground(Theme.CARD_BG);
            rb.setForeground(Theme.TEXT_PRIMARY);
            rb.setBorder(BorderFactory.createEmptyBorder(6, 4, 6, 4));
            group.add(rb);
            optionButtons.add(rb);
            qCard.add(rb);
        }

        JLabel feedbackLabel = new JLabel(" ");
        feedbackLabel.setFont(Theme.FONT_BODY);

        JTextArea explanationArea = new JTextArea();
        explanationArea.setFont(Theme.FONT_BODY);
        explanationArea.setForeground(Theme.TEXT_PRIMARY);
        explanationArea.setLineWrap(true);
        explanationArea.setWrapStyleWord(true);
        explanationArea.setEditable(false);
        explanationArea.setOpaque(false);
        explanationArea.setVisible(false);

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btnRow.setOpaque(false);

        JButton checkBtn = Theme.primaryButton("Check Answer");
        JButton nextBtn = Theme.secondaryButton(
                activeQuestionIndex == activeQuizQuestions.size() - 1 ? "Finish Quiz" : "Next Question →");
        nextBtn.setVisible(false);

        checkBtn.addActionListener(e -> {
            int chosen = -1;
            for (int i = 0; i < optionButtons.size(); i++) {
                if (optionButtons.get(i).isSelected()) {
                    chosen = i;
                    break;
                }
            }
            if (chosen < 0) {
                JOptionPane.showMessageDialog(this, "Please select an answer option first.", "Markiva Quiz", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            if (!currentQuestionChecked) {
                selectedAnswers.add(chosen);
                currentQuestionChecked = true;
            }
            boolean isCorrect = chosen == q.getCorrectIndex();
            feedbackLabel.setText(isCorrect
                    ? "Correct! +25 XP"
                    : "Not quite — Correct answer: " + q.getOptions().get(q.getCorrectIndex()));
            feedbackLabel.setForeground(isCorrect ? Theme.OLIVE_SUCCESS : Theme.TERRACOTTA);

            explanationArea.setText("Cultural Note: " + q.getExplanation());
            explanationArea.setVisible(true);

            for (JRadioButton rb : optionButtons) {
                rb.setEnabled(false);
            }
            checkBtn.setEnabled(false);
            nextBtn.setVisible(true);
            qCard.revalidate();
            qCard.repaint();
        });

        nextBtn.addActionListener(e -> {
            activeQuestionIndex++;
            currentQuestionChecked = false;
            renderActiveQuizQuestion();
        });

        btnRow.add(checkBtn);
        btnRow.add(nextBtn);

        qCard.add(Box.createVerticalStrut(12));
        qCard.add(btnRow);
        qCard.add(Box.createVerticalStrut(10));
        qCard.add(feedbackLabel);
        qCard.add(Box.createVerticalStrut(6));
        qCard.add(explanationArea);

        quizContainer.add(qCard);
        quizContainer.revalidate();
        quizContainer.repaint();
    }

    private void renderQuizSummary() {
        QuizResult result = service.submitQuiz(activeQuizLessonId, activeQuizQuestions, selectedAnswers);
        refreshSidebarStats();

        JPanel summaryCard = new JPanel();
        summaryCard.setLayout(new BoxLayout(summaryCard, BoxLayout.Y_AXIS));
        summaryCard.setBackground(Theme.CARD_BG);
        summaryCard.setBorder(Theme.cardBorder());
        summaryCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel title = new JLabel("Quiz Complete!");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Theme.INDIGO_DARK);

        JLabel score = new JLabel(
                String.format("Score: %d / %d (%d%%)   •   Earned +%d XP",
                        result.getCorrectCount(),
                        result.getTotalQuestions(),
                        result.getScorePercent(),
                        result.getXpEarned()));
        score.setFont(Theme.FONT_HEADING);
        score.setForeground(result.getScorePercent() >= 70 ? Theme.OLIVE_SUCCESS : Theme.TERRACOTTA);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        actions.setOpaque(false);

        JButton retryBtn = Theme.primaryButton("Retake Quiz");
        retryBtn.addActionListener(e -> startQuiz(activeQuizLessonId));

        JButton exploreBtn = Theme.secondaryButton("Back to Explore");
        exploreBtn.addActionListener(e -> showExploreView(false));

        actions.add(retryBtn);
        actions.add(exploreBtn);

        summaryCard.add(title);
        summaryCard.add(Box.createVerticalStrut(10));
        summaryCard.add(score);
        summaryCard.add(Box.createVerticalStrut(16));
        summaryCard.add(actions);

        quizContainer.add(summaryCard);
        quizContainer.revalidate();
        quizContainer.repaint();
    }

    private void showProgressView() {
        headerTitleLabel.setText("User Account & Progress");
        filterBarPanel.setVisible(false);
        highlightNavButton(navProgressBtn);

        progressContainer.removeAll();
        LearnerProgress progress = service.getProgress();

        JPanel profileCard = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 6));
        profileCard.setBackground(Theme.CARD_BG);
        profileCard.setBorder(Theme.cardBorder());
        profileCard.setAlignmentX(Component.LEFT_ALIGNMENT);
        profileCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));

        JTextField nameInput = new JTextField(progress.getLearnerName(), 18);
        nameInput.setFont(Theme.FONT_BODY);
        JButton saveNameBtn = Theme.primaryButton("Update Name");
        saveNameBtn.addActionListener(e -> {
            service.updateLearnerName(nameInput.getText());
            refreshSidebarStats();
            showProgressView();
        });

        profileCard.add(new JLabel("Learner Name:"));
        profileCard.add(nameInput);
        profileCard.add(saveNameBtn);
        profileCard.add(Theme.badgeLabel("Rank: " + progress.getRankTitle(), Theme.SANDSTONE_BG, Theme.INDIGO_DARK));

        JPanel statsGrid = new JPanel(new GridLayout(1, 3, 14, 0));
        statsGrid.setOpaque(false);
        statsGrid.setAlignmentX(Component.LEFT_ALIGNMENT);
        statsGrid.setMaximumSize(new Dimension(Integer.MAX_VALUE, 105));

        int totalLessons = service.getAllLessons().size();
        int completedCount = progress.getCompletedLessonIds().size();
        statsGrid.add(createStatCard("Lessons Completed", completedCount + " / " + totalLessons));
        statsGrid.add(createStatCard("Total Heritage XP", progress.getTotalXp() + " XP"));
        statsGrid.add(createStatCard("Saved Bookmarks", String.valueOf(progress.getBookmarkedLessonIds().size())));

        JPanel barPanel = new JPanel(new BorderLayout(8, 8));
        barPanel.setBackground(Theme.CARD_BG);
        barPanel.setBorder(Theme.cardBorder());
        barPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        barPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 95));

        int pct = service.getCompletionPercentage();
        LearnerProcessor.Summary proc = LearnerProcessor.summarize(progress, service.getAllLessons());
        String nextStepTitle = proc.getNextRecommendedLesson() != null
                ? proc.getNextRecommendedLesson().getTitle()
                : "All lessons completed!";
        JLabel pctLabel = new JLabel(
                "Learner Progressor: " + pct + "% Complete  •  Next Rank: "
                        + proc.getNextRank() + " (" + proc.getXpToNextRank() + " XP left)  •  Next Lesson: " + nextStepTitle);
        pctLabel.setFont(Theme.FONT_SMALL.deriveFont(Font.BOLD));
        pctLabel.setForeground(Theme.INDIGO_DARK);

        JProgressBar bar = new JProgressBar(0, 100);
        bar.setValue(pct);
        bar.setStringPainted(true);
        bar.setForeground(Theme.OLIVE_SUCCESS);
        bar.setPreferredSize(new Dimension(0, 24));

        barPanel.add(pctLabel, BorderLayout.NORTH);
        barPanel.add(bar, BorderLayout.CENTER);

        JPanel scoresCard = new JPanel();
        scoresCard.setLayout(new BoxLayout(scoresCard, BoxLayout.Y_AXIS));
        scoresCard.setBackground(Theme.CARD_BG);
        scoresCard.setBorder(Theme.cardBorder());
        scoresCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel scoresHeading = new JLabel("Best Lesson Quiz Scores");
        scoresHeading.setFont(Theme.FONT_HEADING);
        scoresHeading.setForeground(Theme.INDIGO_DARK);
        scoresCard.add(scoresHeading);
        scoresCard.add(Box.createVerticalStrut(10));

        Map<String, Integer> scores = progress.getBestQuizScoresPercent();
        if (scores.isEmpty()) {
            JLabel none = new JLabel("No lesson quizzes completed yet. Visit Quiz Arena to test your knowledge!");
            none.setFont(Theme.FONT_BODY);
            none.setForeground(Theme.TEXT_MUTED);
            scoresCard.add(none);
        } else {
            for (Lesson lesson : service.getAllLessons()) {
                Integer best = scores.get(lesson.getId());
                if (best != null) {
                    JLabel row = new JLabel("• " + lesson.getTitle() + " — " + best + "%");
                    row.setFont(Theme.FONT_BODY);
                    row.setForeground(Theme.TEXT_PRIMARY);
                    scoresCard.add(row);
                    scoresCard.add(Box.createVerticalStrut(4));
                }
            }
        }

        progressContainer.add(profileCard);
        progressContainer.add(Box.createVerticalStrut(14));
        progressContainer.add(statsGrid);
        progressContainer.add(Box.createVerticalStrut(14));
        progressContainer.add(barPanel);
        progressContainer.add(Box.createVerticalStrut(14));
        progressContainer.add(scoresCard);
        progressContainer.revalidate();
        progressContainer.repaint();

        cardLayout.show(contentCards, CARD_PROGRESS);
    }

    private JPanel createStatCard(String label, String value) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Theme.CARD_BG);
        card.setBorder(Theme.cardBorder());

        JLabel valLabel = new JLabel(value);
        valLabel.setFont(Theme.FONT_TITLE);
        valLabel.setForeground(Theme.TERRACOTTA);

        JLabel titleLabel = new JLabel(label);
        titleLabel.setFont(Theme.FONT_SMALL);
        titleLabel.setForeground(Theme.TEXT_MUTED);

        card.add(valLabel);
        card.add(Box.createVerticalStrut(4));
        card.add(titleLabel);
        return card;
    }

    private void setStatus(String message) {
        if (statusFeedbackLabel != null) {
            statusFeedbackLabel.setText(message);
        }
    }

    private void refreshSidebarStats() {
        LearnerProgress p = service.getProgress();
        sidebarLearnerLabel.setText(p.getLearnerName());
        sidebarEmailLabel.setText(p.getLearnerEmail());
        sidebarClassLabel.setText(p.getLearningClass().getDisplayName());
        sidebarRankLabel.setText(p.getRankTitle());
        sidebarXpLabel.setText(p.getTotalXp() + " XP");
    }
}
