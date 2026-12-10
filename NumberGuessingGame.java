import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.util.ArrayList;
import java.util.Random;

public class NumberGuessingGame extends JFrame {

    // =========================================================
    // COLORS
    // =========================================================

    private final Color BG = new Color(12, 15, 45);
    private final Color PANEL = new Color(23, 28, 65);
    private final Color PANEL2 = new Color(30, 36, 82);

    private final Color PURPLE = new Color(124, 77, 255);
    private final Color BLUE = new Color(40, 150, 255);
    private final Color CYAN = new Color(40, 220, 255);
    private final Color GREEN = new Color(45, 205, 110);
    private final Color ORANGE = new Color(255, 170, 45);
    private final Color RED = new Color(245, 75, 85);
    private final Color PINK = new Color(235, 75, 180);
    private final Color YELLOW = new Color(255, 215, 70);

    private final Color TEXT = new Color(245, 247, 255);
    private final Color MUTED = new Color(175, 185, 215);

    // =========================================================
    // COMPONENTS
    // =========================================================

    private JTextField guessField;

    private JLabel messageLabel;
    private JLabel rangeLabel;

    private JLabel roundLabel;
    private JLabel attemptLabel;
    private JLabel scoreLabel;

    private JLabel historyLabel;

    private JButton easyCard;
    private JButton mediumCard;
    private JButton hardCard;

    private JButton guessButton;
    private JButton newGameButton;
    private JButton playAgainButton;

    private JProgressBar progressBar;

    // =========================================================
    // GAME VARIABLES
    // =========================================================

    private int randomNumber;
    private int attempts;
    private int maxAttempts;
    private int maxNumber;

    private int round = 1;
    private int score = 0;

    private String difficulty = "Medium";

    private final Random random = new Random();

    private final ArrayList<String> history = new ArrayList<>();

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public NumberGuessingGame() {

        setTitle("Number Guessing Game");

        setSize(1250, 800);

        setMinimumSize(new Dimension(1050, 700));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        createApplication();

        startNewRound();
    }

    // =========================================================
    // APPLICATION
    // =========================================================

    private void createApplication() {

        JPanel root = new JPanel(new BorderLayout());

        root.setBackground(BG);

        // LEFT
        root.add(createLeftPanel(), BorderLayout.WEST);

        // CENTER
        root.add(createCenterPanel(), BorderLayout.CENTER);

        // RIGHT
        root.add(createRightPanel(), BorderLayout.EAST);

        setContentPane(root);
    }

    // =========================================================
    // LEFT PANEL
    // =========================================================

    private JPanel createLeftPanel() {

        JPanel panel = new JPanel();

        panel.setPreferredSize(new Dimension(210, 0));

        panel.setBackground(
                new Color(17, 21, 55)
        );

        panel.setLayout(
                new BoxLayout(panel, BoxLayout.Y_AXIS)
        );

        // LOGO
        JPanel logoPanel = new JPanel();

        logoPanel.setOpaque(false);

        logoPanel.setLayout(
                new BoxLayout(
                        logoPanel,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel logoImage =
                new JLabel(
                        createIcon(
                                "target",
                                CYAN,
                                90
                        )
                );

        logoImage.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel logoText =
                new JLabel(
                        "<html><center>"
                                + "<b>NUMBER</b><br>"
                                + "<b>GUESSING</b><br>"
                                + "<font color='#FFD746'>GAME</font>"
                                + "</center></html>"
                );

        logoText.setForeground(TEXT);

        logoText.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        20
                )
        );

        logoText.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        logoPanel.add(
                Box.createVerticalStrut(20)
        );

        logoPanel.add(logoImage);

        logoPanel.add(
                Box.createVerticalStrut(5)
        );

        logoPanel.add(logoText);

        panel.add(logoPanel);

        panel.add(
                Box.createVerticalStrut(30)
        );

        // HOME CARD
        JButton home =
                createNavigationCard(
                        "Home",
                        "Play the game",
                        "home",
                        BLUE
                );

        // SCORE CARD
        JButton score =
                createNavigationCard(
                        "Score",
                        "View your results",
                        "trophy",
                        ORANGE
                );

        // HELP CARD
        JButton help =
                createNavigationCard(
                        "How To Play",
                        "Learn the rules",
                        "bulb",
                        YELLOW
                );

        panel.add(home);

        panel.add(
                Box.createVerticalStrut(12)
        );

        panel.add(score);

        panel.add(
                Box.createVerticalStrut(12)
        );

        panel.add(help);

        panel.add(
                Box.createVerticalGlue()
        );

        // BOTTOM INFO
        JLabel version =
                new JLabel(
                        "<html><center>"
                                + "Java Swing Edition<br>"
                                + "v1.0"
                                + "</center></html>"
                );

        version.setForeground(MUTED);

        version.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        version.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        panel.add(version);

        panel.add(
                Box.createVerticalStrut(20)
        );

        home.addActionListener(e ->
                JOptionPane.showMessageDialog(
                        this,
                        "Welcome! Choose a difficulty and start guessing.",
                        "Welcome",
                        JOptionPane.INFORMATION_MESSAGE
                )
        );

        score.addActionListener(e ->
                showScore()
        );

        help.addActionListener(e ->
                showInstructions()
        );

        return panel;
    }

    // =========================================================
    // NAVIGATION CARD
    // =========================================================

    private JButton createNavigationCard(
            String title,
            String subtitle,
            String icon,
            Color color
    ) {

        JButton button =
                new JButton();

        button.setLayout(
                new BorderLayout(
                        12,
                        0
                )
        );

        button.setPreferredSize(
                new Dimension(
                        180,
                        72
                )
        );

        button.setMaximumSize(
                new Dimension(
                        180,
                        72
                )
        );

        button.setBackground(
                new Color(27, 33, 72)
        );

        button.setForeground(TEXT);

        button.setFocusPainted(false);

        button.setBorder(
                new CompoundBorder(
                        new LineBorder(
                                new Color(
                                        55,
                                        65,
                                        115
                                ),
                                1,
                                true
                        ),
                        new EmptyBorder(
                                8,
                                10,
                                8,
                                10
                        )
                )
        );

        JLabel image =
                new JLabel(
                        createIcon(
                                icon,
                                color,
                                42
                        )
                );

        button.add(
                image,
                BorderLayout.WEST
        );

        JLabel text =
                new JLabel(
                        "<html>"
                                + "<b>"
                                + title
                                + "</b><br>"
                                + "<font color='#AEB9D7'>"
                                + subtitle
                                + "</font>"
                                + "</html>"
                );

        text.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        13
                )
        );

        button.add(
                text,
                BorderLayout.CENTER
        );

        // Hover
        button.addMouseListener(
                new MouseAdapter() {

                    @Override
                    public void mouseEntered(
                            MouseEvent e
                    ) {

                        button.setBackground(
                                new Color(
                                        45,
                                        52,
                                        105
                                )
                        );
                    }

                    @Override
                    public void mouseExited(
                            MouseEvent e
                    ) {

                        button.setBackground(
                                new Color(
                                        27,
                                        33,
                                        72
                                )
                        );
                    }
                }
        );

        return button;
    }

    // =========================================================
    // CENTER PANEL
    // =========================================================

    private JPanel createCenterPanel() {

        JPanel center =
                new JPanel(
                        new BorderLayout(
                                15,
                                15
                        )
                );

        center.setBackground(BG);

        center.setBorder(
                new EmptyBorder(
                        20,
                        15,
                        20,
                        15
                )
        );

        // HEADER
        JPanel header =
                new JPanel(
                        new BorderLayout()
                );

        header.setOpaque(false);

        JLabel heading =
                new JLabel(
                        "Guess the Secret Number"
                );

        heading.setForeground(TEXT);

        heading.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        30
                )
        );

        JLabel subHeading =
                new JLabel(
                        "Use your logic • Follow the hints • Beat your score"
                );

        subHeading.setForeground(MUTED);

        subHeading.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        JPanel headingText =
                new JPanel();

        headingText.setOpaque(false);

        headingText.setLayout(
                new BoxLayout(
                        headingText,
                        BoxLayout.Y_AXIS
                )
        );

        headingText.add(heading);

        headingText.add(
                Box.createVerticalStrut(5)
        );

        headingText.add(subHeading);

        header.add(
                headingText,
                BorderLayout.WEST
        );

        center.add(
                header,
                BorderLayout.NORTH
        );

        // MAIN
        JPanel game =
                new JPanel();

        game.setBackground(PANEL);

        game.setLayout(
                new BoxLayout(
                        game,
                        BoxLayout.Y_AXIS
                )
        );

        game.setBorder(
                new CompoundBorder(
                        new LineBorder(
                                new Color(
                                        50,
                                        60,
                                        120
                                ),
                                1,
                                true
                        ),
                        new EmptyBorder(
                                20,
                                25,
                                20,
                                25
                        )
                )
        );

        // DIFFICULTY
        JLabel difficultyTitle =
                new JLabel(
                        "CHOOSE YOUR CHALLENGE"
                );

        difficultyTitle.setForeground(
                TEXT
        );

        difficultyTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        15
                )
        );

        difficultyTitle.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        game.add(
                difficultyTitle
        );

        game.add(
                Box.createVerticalStrut(15)
        );

        JPanel difficulties =
                new JPanel(
                        new GridLayout(
                                1,
                                3,
                                15,
                                0
                        )
                );

        difficulties.setOpaque(false);

        easyCard =
                createDifficultyCard(
                        "EASY",
                        "1 - 50",
                        "10 Chances",
                        "smile",
                        GREEN
                );

        mediumCard =
                createDifficultyCard(
                        "MEDIUM",
                        "1 - 100",
                        "7 Chances",
                        "target",
                        BLUE
                );

        hardCard =
                createDifficultyCard(
                        "HARD",
                        "1 - 200",
                        "5 Chances",
                        "fire",
                        PINK
                );

        difficulties.add(easyCard);

        difficulties.add(mediumCard);

        difficulties.add(hardCard);

        game.add(
                difficulties
        );

        game.add(
                Box.createVerticalStrut(20)
        );

        // STATUS CARDS
        JPanel stats =
                new JPanel(
                        new GridLayout(
                                1,
                                3,
                                12,
                                0
                        )
                );

        stats.setOpaque(false);

        stats.add(
                createStatCard(
                        "ROUND",
                        "🎲",
                        "1"
                )
        );

        stats.add(
                createStatCard(
                        "ATTEMPTS",
                        "❤️",
                        "0 / 7"
                )
        );

        stats.add(
                createStatCard(
                        "SCORE",
                        "⭐",
                        "0"
                )
        );

        game.add(stats);

        game.add(
                Box.createVerticalStrut(25)
        );

        // RANGE CARD
        JPanel rangeCard =
                new JPanel();

        rangeCard.setBackground(
                new Color(
                        18,
                        25,
                        65
                )
        );

        rangeCard.setLayout(
                new BoxLayout(
                        rangeCard,
                        BoxLayout.Y_AXIS
                )
        );

        rangeCard.setBorder(
                new CompoundBorder(
                        new LineBorder(
                                CYAN,
                                2,
                                true
                        ),
                        new EmptyBorder(
                                15,
                                15,
                                15,
                                15
                        )
                )
        );

        rangeLabel =
                new JLabel(
                        "GUESS A NUMBER"
                );

        rangeLabel.setForeground(
                TEXT
        );

        rangeLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        28
                )
        );

        rangeLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        rangeCard.add(
                rangeLabel
        );

        game.add(rangeCard);

        game.add(
                Box.createVerticalStrut(20)
        );

        // INPUT
        JPanel input =
                new JPanel(
                        new BorderLayout(
                                12,
                                0
                        )
                );

        input.setOpaque(false);

        guessField =
                new JTextField();

        guessField.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        26
                )
        );

        guessField.setHorizontalAlignment(
                JTextField.CENTER
        );

        guessField.setPreferredSize(
                new Dimension(
                        200,
                        65
                )
        );

        guessField.setBackground(
                new Color(
                        245,
                        247,
                        255
                )
        );

        guessField.setForeground(
                new Color(
                        25,
                        30,
                        65
                )
        );

        guessField.setBorder(
                new CompoundBorder(
                        new LineBorder(
                                BLUE,
                                2,
                                true
                        ),
                        new EmptyBorder(
                                5,
                                15,
                                5,
                                15
                        )
                )
        );

        input.add(
                guessField,
                BorderLayout.CENTER
        );

        guessButton =
                new JButton(
                        "GUESS  ➜"
                );

        guessButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        19
                )
        );

        guessButton.setForeground(
                Color.WHITE
        );

        guessButton.setBackground(
                GREEN
        );

        guessButton.setFocusPainted(false);

        guessButton.setPreferredSize(
                new Dimension(
                        170,
                        65
                )
        );

        input.add(
                guessButton,
                BorderLayout.EAST
        );

        game.add(input);

        game.add(
                Box.createVerticalStrut(15)
        );

        // MESSAGE
        JPanel messagePanel =
                new JPanel(
                        new BorderLayout()
                );

        messagePanel.setBackground(
                new Color(
                        38,
                        43,
                        88
                )
        );

        messagePanel.setBorder(
                new CompoundBorder(
                        new LineBorder(
                                PURPLE,
                                1,
                                true
                        ),
                        new EmptyBorder(
                                12,
                                10,
                                12,
                                10
                        )
                )
        );

        messageLabel =
                new JLabel(
                        "💡 Make your first guess!",
                        SwingConstants.CENTER
                );

        messageLabel.setForeground(
                TEXT
        );

        messageLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        17
                )
        );

        messagePanel.add(
                messageLabel
        );

        game.add(messagePanel);

        game.add(
                Box.createVerticalStrut(15)
        );

        // PROGRESS
        progressBar =
                new JProgressBar();

        progressBar.setStringPainted(true);

        progressBar.setString(
                "0 / 7 attempts"
        );

        progressBar.setForeground(
                CYAN
        );

        progressBar.setBackground(
                new Color(
                        45,
                        50,
                        85
                )
        );

        progressBar.setPreferredSize(
                new Dimension(
                        100,
                        25
                )
        );

        game.add(progressBar);

        game.add(
                Box.createVerticalGlue()
        );

        // NEW GAME
        newGameButton =
                new JButton(
                        "🔄  NEW ROUND"
                );

        newGameButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        15
                )
        );

        newGameButton.setForeground(
                Color.WHITE
        );

        newGameButton.setBackground(
                PURPLE
        );

        newGameButton.setFocusPainted(false);

        newGameButton.setPreferredSize(
                new Dimension(
                        180,
                        50
                )
        );

        game.add(
                newGameButton
        );

        center.add(
                game,
                BorderLayout.CENTER
        );

        // EVENTS
        guessButton.addActionListener(
                e -> checkGuess()
        );

        guessField.addActionListener(
                e -> checkGuess()
        );

        easyCard.addActionListener(
                e -> changeDifficulty("Easy")
        );

        mediumCard.addActionListener(
                e -> changeDifficulty("Medium")
        );

        hardCard.addActionListener(
                e -> changeDifficulty("Hard")
        );

        newGameButton.addActionListener(
                e -> {
                    round++;
                    startNewRound();
                }
        );

        return center;
    }

    // =========================================================
    // DIFFICULTY CARD
    // =========================================================

    private JButton createDifficultyCard(
            String title,
            String range,
            String attemptsText,
            String icon,
            Color color
    ) {

        JButton card =
                new JButton();

        card.setLayout(
                new BorderLayout()
        );

        card.setBackground(
                new Color(
                        31,
                        38,
                        80
                )
        );

        card.setForeground(
                TEXT
        );

        card.setFocusPainted(false);

        card.setPreferredSize(
                new Dimension(
                        200,
                        125
                )
        );

        card.setBorder(
                new CompoundBorder(
                        new LineBorder(
                                new Color(
                                        55,
                                        65,
                                        115
                                ),
                                2,
                                true
                        ),
                        new EmptyBorder(
                                10,
                                10,
                                10,
                                10
                        )
                )
        );

        JLabel image =
                new JLabel(
                        createIcon(
                                icon,
                                color,
                                45
                        )
                );

        image.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        card.add(
                image,
                BorderLayout.WEST
        );

        JLabel information =
                new JLabel(
                        "<html>"
                                + "<font size='5'><b>"
                                + title
                                + "</b></font><br>"
                                + "<font color='#FFFFFF'>"
                                + range
                                + "</font><br>"
                                + "<font color='#AEB9D7'>"
                                + attemptsText
                                + "</font>"
                                + "</html>"
                );

        card.add(
                information,
                BorderLayout.CENTER
        );

        // Hover animation
        card.addMouseListener(
                new MouseAdapter() {

                    @Override
                    public void mouseEntered(
                            MouseEvent e
                    ) {

                        card.setBackground(
                                new Color(
                                        50,
                                        60,
                                        115
                                )
                        );

                        card.setBorder(
                                new CompoundBorder(
                                        new LineBorder(
                                                color,
                                                3,
                                                true
                                        ),
                                        new EmptyBorder(
                                                9,
                                                9,
                                                9,
                                                9
                                        )
                                )
                        );
                    }

                    @Override
                    public void mouseExited(
                            MouseEvent e
                    ) {

                        card.setBackground(
                                new Color(
                                        31,
                                        38,
                                        80
                                )
                        );

                        card.setBorder(
                                new CompoundBorder(
                                        new LineBorder(
                                                new Color(
                                                        55,
                                                        65,
                                                        115
                                                ),
                                                2,
                                                true
                                        ),
                                        new EmptyBorder(
                                                10,
                                                10,
                                                10,
                                                10
                                        )
                                )
                        );
                    }
                }
        );

        return card;
    }

    // =========================================================
    // STAT CARD
    // =========================================================

    private JPanel createStatCard(
            String title,
            String icon,
            String value
    ) {

        JPanel card =
                new JPanel(
                        new BorderLayout()
                );

        card.setBackground(
                PANEL2
        );

        card.setBorder(
                new CompoundBorder(
                        new LineBorder(
                                new Color(
                                        65,
                                        75,
                                        130
                                ),
                                1,
                                true
                        ),
                        new EmptyBorder(
                                10,
                                10,
                                10,
                                10
                        )
                )
        );

        JLabel iconLabel =
                new JLabel(
                        icon
                );

        iconLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        24
                )
        );

        card.add(
                iconLabel,
                BorderLayout.WEST
        );

        JLabel text =
                new JLabel(
                        "<html>"
                                + "<font color='#AEB9D7'>"
                                + title
                                + "</font><br>"
                                + "<font color='#FFFFFF' size='5'>"
                                + value
                                + "</font>"
                                + "</html>"
                );

        card.add(
                text,
                BorderLayout.CENTER
        );

        if (title.equals("ROUND"))
            roundLabel = text;

        if (title.equals("ATTEMPTS"))
            attemptLabel = text;

        if (title.equals("SCORE"))
            scoreLabel = text;

        return card;
    }

    // =========================================================
    // RIGHT PANEL
    // =========================================================

    private JPanel createRightPanel() {

        JPanel panel =
                new JPanel();

        panel.setPreferredSize(
                new Dimension(
                        240,
                        0
                )
        );

        panel.setBackground(
                new Color(
                        17,
                        21,
                        55
                )
        );

        panel.setLayout(
                new BoxLayout(
                        panel,
                        BoxLayout.Y_AXIS
                )
        );

        panel.add(
                Box.createVerticalStrut(20)
        );

        // SCORE
        JPanel scoreCard =
                new JPanel();

        scoreCard.setBackground(
                new Color(
                        35,
                        30,
                        90
                )
        );

        scoreCard.setLayout(
                new BoxLayout(
                        scoreCard,
                        BoxLayout.Y_AXIS
                )
        );

        scoreCard.setBorder(
                new CompoundBorder(
                        new LineBorder(
                                ORANGE,
                                2,
                                true
                        ),
                        new EmptyBorder(
                                20,
                                10,
                                20,
                                10
                        )
                )
        );

        JLabel trophy =
                new JLabel(
                        createIcon(
                                "trophy",
                                YELLOW,
                                60
                        )
                );

        trophy.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        scoreCard.add(trophy);

        JLabel title =
                new JLabel(
                        "TOTAL SCORE"
                );

        title.setForeground(
                MUTED
        );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        title.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        scoreCard.add(title);

        JLabel score =
                new JLabel(
                        "0"
                );

        score.setForeground(
                YELLOW
        );

        score.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        45
                )
        );

        score.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        panel.add(scoreCard);

        panel.add(
                Box.createVerticalStrut(20)
        );

        // HISTORY
        JLabel historyTitle =
                new JLabel(
                        "📋  RECENT ROUNDS"
                );

        historyTitle.setForeground(
                TEXT
        );

        historyTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                )
        );

        historyTitle.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        panel.add(historyTitle);

        panel.add(
                Box.createVerticalStrut(10)
        );

        historyLabel =
                new JLabel(
                        "<html><center>"
                                + "No rounds yet"
                                + "</center></html>"
                );

        historyLabel.setForeground(
                MUTED
        );

        historyLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        13
                )
        );

        historyLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        panel.add(
                historyLabel
        );

        panel.add(
                Box.createVerticalGlue()
        );

        JLabel brain =
                new JLabel(
                        createIcon(
                                "brain",
                                PINK,
                                75
                        )
                );

        brain.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        panel.add(brain);

        JLabel think =
                new JLabel(
                        "Think before you guess!"
                );

        think.setForeground(
                TEXT
        );

        think.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        think.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        panel.add(think);

        panel.add(
                Box.createVerticalStrut(25)
        );

        return panel;
    }

    // =========================================================
    // CUSTOM ICON GENERATOR
    // =========================================================

    private ImageIcon createIcon(
            String type,
            Color color,
            int size
    ) {

        BufferedImageWrapper image =
                new BufferedImageWrapper(
                        size,
                        size
                );

        Graphics2D g =
                image.graphics;

        g.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        int center = size / 2;

        g.setStroke(
                new BasicStroke(
                        Math.max(
                                2,
                                size / 12
                        ),
                        BasicStroke.CAP_ROUND,
                        BasicStroke.JOIN_ROUND
                )
        );

        if (type.equals("target")) {

            g.setColor(color);
            g.drawOval(
                    5,
                    5,
                    size - 10,
                    size - 10
            );

            g.setColor(Color.WHITE);
            g.drawOval(
                    15,
                    15,
                    size - 30,
                    size - 30
            );

            g.setColor(color);
            g.fillOval(
                    size / 3,
                    size / 3,
                    size / 3,
                    size / 3
            );

            g.drawLine(
                    center,
                    center,
                    size - 5,
                    5
            );

        } else if (type.equals("trophy")) {

            g.setColor(color);

            g.fillRoundRect(
                    size / 4,
                    8,
                    size / 2,
                    size / 2,
                    10,
                    10
            );

            g.drawLine(
                    size / 2,
                    size / 2 + 10,
                    size / 2,
                    size - 12
            );

            g.fillRect(
                    size / 4,
                    size - 12,
                    size / 2,
                    6
            );

        } else if (type.equals("bulb")) {

            g.setColor(YELLOW);

            g.fillOval(
                    size / 4,
                    5,
                    size / 2,
                    size / 2
            );

            g.setColor(Color.WHITE);

            g.drawLine(
                    center,
                    size / 2,
                    center,
                    size - 10
            );

            g.drawLine(
                    size / 3,
                    size - 8,
                    2 * size / 3,
                    size - 8
            );

        } else if (type.equals("home")) {

            g.setColor(color);

            Polygon roof =
                    new Polygon();

            roof.addPoint(
                    center,
                    5
            );

            roof.addPoint(
                    size - 5,
                    size / 2
            );

            roof.addPoint(
                    5,
                    size / 2
            );

            g.fillPolygon(roof);

            g.fillRect(
                    size / 5,
                    size / 2,
                    3 * size / 5,
                    size / 2 - 5
            );

            g.setColor(
                    Color.WHITE
            );

            g.fillRect(
                    size / 2 - 5,
                    size - 20,
                    10,
                    15
            );

        } else if (type.equals("smile")) {

            g.setColor(color);

            g.fillOval(
                    5,
                    5,
                    size - 10,
                    size - 10
            );

            g.setColor(
                    new Color(
                            30,
                            30,
                            50
                    )
            );

            g.fillOval(
                    size / 3 - 4,
                    size / 3,
                    6,
                    8
            );

            g.fillOval(
                    2 * size / 3 - 4,
                    size / 3,
                    6,
                    8
            );

            g.drawArc(
                    size / 3,
                    size / 2,
                    size / 3,
                    size / 4,
                    200,
                    140
            );

        } else if (type.equals("fire")) {

            g.setColor(
                    new Color(
                            255,
                            80,
                            40
                    )
            );

            Polygon flame =
                    new Polygon();

            flame.addPoint(
                    center,
                    5
            );

            flame.addPoint(
                    size - 10,
                    size / 2
            );

            flame.addPoint(
                    2 * size / 3,
                    size - 5
            );

            flame.addPoint(
                    size / 3,
                    size - 5
            );

            flame.addPoint(
                    10,
                    size / 2
            );

            g.fillPolygon(
                    flame
            );

            g.setColor(
                    YELLOW
            );

            g.fillOval(
                    size / 3,
                    size / 2,
                    size / 3,
                    size / 3
            );

        } else if (type.equals("brain")) {

            g.setColor(
                    color
            );

            g.fillOval(
                    5,
                    10,
                    size / 2,
                    size - 20
            );

            g.fillOval(
                    size / 2 - 5,
                    5,
                    size / 2,
                    size - 15
            );

            g.setColor(
                    Color.WHITE
            );

            g.drawLine(
                    size / 2,
                    15,
                    size / 2,
                    size - 15
            );

            g.drawArc(
                    10,
                    20,
                    size / 3,
                    size / 3,
                    90,
                    180
            );

            g.drawArc(
                    size / 2,
                    25,
                    size / 3,
                    size / 3,
                    90,
                    180
            );
        }

        g.dispose();

        return new ImageIcon(
                image.image
        );
    }

    // =========================================================
    // IMAGE WRAPPER
    // =========================================================

    private static class BufferedImageWrapper {

        Image image;

        Graphics2D graphics;

        BufferedImageWrapper(
                int width,
                int height
        ) {

            java.awt.image.BufferedImage buffered =
                    new java.awt.image.BufferedImage(
                            width,
                            height,
                            java.awt.image.BufferedImage.TYPE_INT_ARGB
                    );

            image = buffered;

            graphics =
                    buffered.createGraphics();
        }
    }

    // =========================================================
    // START ROUND
    // =========================================================

    private void startNewRound() {

        if (difficulty.equals("Easy")) {

            maxNumber = 50;
            maxAttempts = 10;

        } else if (difficulty.equals("Medium")) {

            maxNumber = 100;
            maxAttempts = 7;

        } else {

            maxNumber = 200;
            maxAttempts = 5;
        }

        randomNumber =
                random.nextInt(
                        maxNumber
                ) + 1;

        attempts = 0;

        guessField.setText("");

        guessField.setEnabled(true);

        guessButton.setEnabled(true);

        rangeLabel.setText(
                "Guess between 1 and "
                        + maxNumber
        );

        messageLabel.setText(
                "💡 Make your first guess!"
        );

        progressBar.setMaximum(
                maxAttempts
        );

        progressBar.setValue(0);

        progressBar.setString(
                "0 / "
                        + maxAttempts
                        + " attempts"
        );

        updateStats();

        guessField.requestFocus();
    }

    // =========================================================
    // CHANGE DIFFICULTY
    // =========================================================

    private void changeDifficulty(
            String selected
    ) {

        difficulty =
                selected;

        round++;

        startNewRound();

        messageLabel.setText(
                "🎮 "
                        + selected
                        + " mode selected!"
        );
    }

    // =========================================================
    // CHECK GUESS
    // =========================================================

    private void checkGuess() {

        String input =
                guessField
                        .getText()
                        .trim();

        if (input.isEmpty()) {

            messageLabel.setText(
                    "⚠ Enter a number first!"
            );

            return;
        }

        int guess;

        try {

            guess =
                    Integer.parseInt(
                            input
                    );

        } catch (
                NumberFormatException e
        ) {

            messageLabel.setText(
                    "⚠ Numbers only!"
            );

            return;
        }

        if (
                guess < 1
                        ||
                guess > maxNumber
        ) {

            messageLabel.setText(
                    "⚠ Choose a number from 1 to "
                            + maxNumber
            );

            return;
        }

        attempts++;

        progressBar.setValue(
                attempts
        );

        progressBar.setString(
                attempts
                        + " / "
                        + maxAttempts
                        + " attempts"
        );

        updateStats();

        // CORRECT
        if (guess == randomNumber) {

            score++;

            messageLabel.setText(
                    "🎉 CORRECT! You found it!"
            );

            addHistory(
                    "Round "
                            + round
                            + " • "
                            + attempts
                            + " attempts"
            );

            guessButton.setEnabled(false);

            guessField.setEnabled(false);

            showWinDialog();

            return;
        }

        // HIGH
        if (guess > randomNumber) {

            messageLabel.setText(
                    "⬇ TOO HIGH! Try a smaller number."
            );

        }

        // LOW
        else {

            messageLabel.setText(
                    "⬆ TOO LOW! Try a bigger number."
            );
        }

        // LOST
        if (attempts >= maxAttempts) {

            messageLabel.setText(
                    "❌ GAME OVER! Number: "
                            + randomNumber
            );

            addHistory(
                    "Round "
                            + round
                            + " • Lost ("
                            + randomNumber
                            + ")"
            );

            guessButton.setEnabled(false);

            guessField.setEnabled(false);

            showLostDialog();

            return;
        }

        guessField.setText("");

        guessField.requestFocus();
    }

    // =========================================================
    // UPDATE STATS
    // =========================================================

    private void updateStats() {

        roundLabel.setText(
                "<html><font color='#AEB9D7'>"
                        + "ROUND"
                        + "</font><br>"
                        + "<font color='#FFFFFF' size='5'>"
                        + round
                        + "</font></html>"
        );

        attemptLabel.setText(
                "<html><font color='#AEB9D7'>"
                        + "ATTEMPTS"
                        + "</font><br>"
                        + "<font color='#FFFFFF' size='5'>"
                        + attempts
                        + " / "
                        + maxAttempts
                        + "</font></html>"
        );

        scoreLabel.setText(
                "<html><font color='#AEB9D7'>"
                        + "SCORE"
                        + "</font><br>"
                        + "<font color='#FFD746' size='5'>"
                        + score
                        + "</font></html>"
        );
    }

    // =========================================================
    // HISTORY
    // =========================================================

    private void addHistory(
            String result
    ) {

        history.add(
                result
        );

        StringBuilder html =
                new StringBuilder(
                        "<html><center>"
                );

        int count = 0;

        for (
                int i = history.size() - 1;
                i >= 0 && count < 5;
                i--
        ) {

            html.append(
                    "• "
            );

            html.append(
                    history.get(i)
            );

            html.append(
                    "<br><br>"
            );

            count++;
        }

        html.append(
                "</center></html>"
        );

        historyLabel.setText(
                html.toString()
        );
    }

    // =========================================================
    // WIN POPUP
    // =========================================================

    private void showWinDialog() {

        JDialog dialog =
                new JDialog(
                        this,
                        "You Won!",
                        true
                );

        dialog.setSize(
                450,
                400
        );

        dialog.setLocationRelativeTo(
                this
        );

        JPanel panel =
                new JPanel();

        panel.setBackground(
                new Color(
                        18,
                        25,
                        65
                )
        );

        panel.setLayout(
                new BoxLayout(
                        panel,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel trophy =
                new JLabel(
                        createIcon(
                                "trophy",
                                YELLOW,
                                80
                        )
                );

        trophy.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel title =
                new JLabel(
                        "CORRECT!"
                );

        title.setForeground(
                GREEN
        );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        35
                )
        );

        title.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel result =
                new JLabel(
                        "You guessed it in "
                                + attempts
                                + " attempts!"
                );

        result.setForeground(
                TEXT
        );

        result.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        result.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel points =
                new JLabel(
                        "⭐ Score: "
                                + score
                );

        points.setForeground(
                YELLOW
        );

        points.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        22
                )
        );

        points.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        playAgainButton =
                new JButton(
                        "🔄  PLAY AGAIN"
                );

        playAgainButton.setBackground(
                GREEN
        );

        playAgainButton.setForeground(
                Color.WHITE
        );

        playAgainButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        playAgainButton.setFocusPainted(
                false
        );

        playAgainButton.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        playAgainButton.addActionListener(
                e -> {

                    round++;

                    startNewRound();

                    dialog.dispose();
                }
        );

        panel.add(
                Box.createVerticalStrut(20)
        );

        panel.add(trophy);

        panel.add(
                Box.createVerticalStrut(10)
        );

        panel.add(title);

        panel.add(
                Box.createVerticalStrut(10)
        );

        panel.add(result);

        panel.add(points);

        panel.add(
                Box.createVerticalStrut(25)
        );

        panel.add(playAgainButton);

        dialog.add(panel);

        dialog.setVisible(true);
    }

    // =========================================================
    // LOST POPUP
    // =========================================================

    private void showLostDialog() {

        JOptionPane.showMessageDialog(
                this,
                "😢 Better luck next time!\n\n"
                        + "The secret number was: "
                        + randomNumber,
                "Game Over",
                JOptionPane.ERROR_MESSAGE
        );
    }

    // =========================================================
    // SCORE
    // =========================================================

    private void showScore() {

        StringBuilder text =
                new StringBuilder();

        text.append(
                "🏆 YOUR SCORE\n\n"
        );

        text.append(
                "Current Score: "
                        + score
                        + "\n\n"
        );

        text.append(
                "Recent Rounds:\n\n"
        );

        if (history.isEmpty()) {

            text.append(
                    "No completed rounds yet."
            );

        } else {

            for (
                    String item :
                    history
            ) {

                text.append(
                        "• "
                );

                text.append(
                        item
                );

                text.append(
                        "\n"
                );
            }
        }

        JOptionPane.showMessageDialog(
                this,
                text.toString(),
                "Score Board",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // =========================================================
    // INSTRUCTIONS
    // =========================================================

    private void showInstructions() {

        JOptionPane.showMessageDialog(
                this,
                "🎯 HOW TO PLAY\n\n"
                        + "1. Select a difficulty.\n\n"
                        + "2. The computer chooses a secret number.\n\n"
                        + "3. Enter your guess.\n\n"
                        + "4. You will receive:\n"
                        + "   ⬆ Too Low\n"
                        + "   ⬇ Too High\n"
                        + "   🎉 Correct\n\n"
                        + "5. Guess the number before your attempts run out.\n\n"
                        + "Easy   → 1-50   → 10 attempts\n"
                        + "Medium → 1-100  → 7 attempts\n"
                        + "Hard   → 1-200  → 5 attempts",
                "How To Play",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // =========================================================
    // MAIN
    // =========================================================

    public static void main(
            String[] args
    ) {

        SwingUtilities.invokeLater(
                () -> {

                    NumberGuessingGame game =
                            new NumberGuessingGame();

                    game.setVisible(true);
                }
        );
    }
}
