import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.swing.*;

public class HomeFrame extends BaseFrame {

    private JLabel budgetLabel, spentLabel, remainLabel;
    private JProgressBar progressBar;
    private JPanel expensePanel;

    public HomeFrame() {
        super("Student Finance Tracker");
    }

    @Override
    protected int getNavIndex() {
        return 0;
    }

    @Override
    protected void buildContent() {
        buildHeader();
        buildBudgetCard();
        buildProgressSection();
        buildAddButton();
        buildExpenseSection();
        refreshExpenses();
    }

    void buildHeader() {

        JPanel header = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(ACCENT_MAIN);
                g2.fillRoundRect(0, 0, getWidth(), getHeight() + 20, 24, 24);
                g2.dispose();
            }
        };

        header.setOpaque(false);
        header.setBounds(0, 0, 350, 90);

        String greeting;
        int h = java.time.LocalTime.now().getHour();
        if (h < 12)
            greeting = "Good Morning,";
        else if (h < 17)
            greeting = "Good Afternoon,";
        else
            greeting = "Good Evening,";

        JLabel greetLbl = makeLabel(greeting, new Color(220, 210, 255), FONT_SMALL, 16, 14, 200, 18);
        greetLbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        header.add(greetLbl);

        JLabel nameLbl = makeLabel(AppUser.getInstance().getUsername() + "  \uD83D\uDC4B",
                TEXT_PRIMARY, new Font("Segoe UI", Font.BOLD, 20), 16, 32, 220, 30);
        nameLbl.setFont(new Font("Segoe UI Emoji", Font.BOLD, 20));
        header.add(nameLbl);

        JButton setBudget = makeButton("Set Budget", 230, 26, 100, 32, new Color(55, 38, 140));
        setBudget.setFont(new Font("Segoe UI", Font.BOLD, 11));
        setBudget.addActionListener(e -> openBudgetDialog());
        header.add(setBudget);
        mainPanel.add(header);
    }

    void buildBudgetCard() {
        RoundedPanel card = makeCard(5, 104, 326, 145, 18, new Color(114, 84, 222, 60));

        JPanel gradCard = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(80, 55, 175));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 18, 18);

                g2.setColor(new Color(255, 255, 255, 12));
                g2.fillOval(200, -30, 160, 160);
                g2.fillOval(240, 60, 100, 100);
                g2.dispose();
            }
        };
        gradCard.setOpaque(false);
        gradCard.setBounds(0, 0, 326, 145);
        gradCard.setLayout(null);

        JLabel totalLbl = makeLabel("Total Budget", new Color(210, 200, 240),
                new Font("Segoe UI", Font.PLAIN, 12), 16, 14, 200, 18);
        gradCard.add(totalLbl);

        budgetLabel = makeLabel(AppUser.getInstance().getCurrencySymbol() + AppUser.getInstance().getTotalBudget(),
                TEXT_PRIMARY, new Font("Segoe UI", Font.BOLD, 30), 16, 34, 260, 40);
        gradCard.add(budgetLabel);

        RoundedPanel spentBox = makeCard(16, 95, 135, 38, 10, new Color(0, 0, 0, 50));
        JLabel spentTitle = makeLabel("Spent", new Color(180, 170, 210), new Font("Segoe UI", Font.PLAIN, 10), 10, 4,
                100, 14);
        spentLabel = makeLabel(AppUser.getInstance().getCurrencySymbol() + AppUser.getInstance().getTotalSpent(),
                TEXT_PRIMARY, new Font("Segoe UI", Font.BOLD, 13), 10, 18, 115, 16);
        spentBox.add(spentTitle);
        spentBox.add(spentLabel);
        gradCard.add(spentBox);

        RoundedPanel remainBox = makeCard(163, 95, 147, 38, 10, new Color(0, 0, 0, 50));
        JLabel remainTitle = makeLabel("Remaining", new Color(180, 170, 210), new Font("Segoe UI", Font.PLAIN, 10), 10,
                4, 120, 14);
        remainLabel = makeLabel(AppUser.getInstance().getCurrencySymbol() + AppUser.getInstance().getRemaining(),
                TEXT_PRIMARY, new Font("Segoe UI", Font.BOLD, 13), 10, 18, 127, 16);
        remainBox.add(remainTitle);
        remainBox.add(remainLabel);
        gradCard.add(remainBox);

        card.add(gradCard);
        mainPanel.add(card);
    }

    void buildProgressSection() {
        JLabel pctLbl = makeLabel("Budget Used", TEXT_MUTED, new Font("Segoe UI", Font.PLAIN, 11), 15, 260, 200, 16);
        mainPanel.add(pctLbl);

        progressBar = new JProgressBar(0, 100);
        progressBar.setBounds(15, 280, 320, 8);
        progressBar.setForeground(ACCENT_LIGHT);
        progressBar.setBackground(new Color(35, 30, 55));
        progressBar.setBorderPainted(false);
        progressBar.setValue(0);
        mainPanel.add(progressBar);
    }

    void buildAddButton() {
        RoundedPanel addPanel = makeCard(15, 300, 320, 52, 14, BG_CARD);
        addPanel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        RoundedPanel plusBtn = makeCard(10, 8, 36, 36, 10, ACCENT_MAIN);
        JLabel plusLbl = makeLabel("+", TEXT_PRIMARY, new Font("Arial", Font.BOLD, 22), 7, -2, 22, 38);
        plusLbl.setHorizontalAlignment(SwingConstants.CENTER);
        plusBtn.add(plusLbl);

        JLabel tapLbl = makeLabel("  Tap to add an expense...", TEXT_HINT, FONT_BODY, 54, 16, 240, 20);
        addPanel.add(plusBtn);
        addPanel.add(tapLbl);

        addPanel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                openAddExpenseDialog();
            }

            public void mouseEntered(MouseEvent e) {
                addPanel.setBackground(BG_CARD2);
                addPanel.repaint();
            }

            public void mouseExited(MouseEvent e) {
                addPanel.setBackground(BG_CARD);
                addPanel.repaint();
            }
        });

        mainPanel.add(addPanel);
    }

    void buildExpenseSection() {
        JLabel recentLbl = makeLabel("Recent Expenses", TEXT_MUTED, new Font("Segoe UI", Font.BOLD, 12), 15, 364, 200,
                18);
        mainPanel.add(recentLbl);

        expensePanel = new JPanel();
        expensePanel.setLayout(new BoxLayout(expensePanel, BoxLayout.Y_AXIS));
        expensePanel.setBackground(BG_DARK);

        JScrollPane scroll = new JScrollPane(expensePanel);
        scroll.setBounds(15, 386, 320, 220);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(BG_DARK);
        scroll.getVerticalScrollBar().setPreferredSize(new Dimension(4, 0));
        mainPanel.add(scroll);
    }

    void refreshExpenses() {
        AppUser u = AppUser.getInstance();
        String sym = u.getCurrencySymbol();

        if (budgetLabel != null)
            budgetLabel.setText(sym + u.getTotalBudget());
        if (spentLabel != null)
            spentLabel.setText(sym + u.getTotalSpent());
        if (remainLabel != null)
            remainLabel.setText(sym + u.getRemaining());

        if (u.getTotalBudget() > 0) {
            int pct = Math.min((u.getTotalSpent() * 100) / u.getTotalBudget(), 100);
            progressBar.setValue(pct);
            progressBar.setForeground(
                    pct < 60 ? ACCENT_LIGHT : pct < 85 ? WARNING : DANGER);
        }

        expensePanel.removeAll();
        if (u.getExpenseCount() == 0) {
            JLabel empty = new JLabel("No expenses added yet.", SwingConstants.CENTER);
            empty.setForeground(TEXT_HINT);
            empty.setFont(new Font("Segoe UI", Font.ITALIC, 12));
            empty.setAlignmentX(Component.CENTER_ALIGNMENT);
            expensePanel.add(Box.createVerticalStrut(20));
            expensePanel.add(empty);
        }
        java.util.ArrayList<String[]> exps = u.getExpenses();
        for (int i = exps.size() - 1; i >= 0; i--) {
            String[] exp = exps.get(i);
            expensePanel.add(buildExpenseRow(exp[0], exp[1], exp[2]));
            expensePanel.add(Box.createVerticalStrut(5));
        }
        expensePanel.revalidate();
        expensePanel.repaint();
    }

    JPanel buildExpenseRow(String name, String amount, String date) {
        RoundedPanel row = new RoundedPanel(10, BG_CARD);
        row.setLayout(null);
        row.setMaximumSize(new Dimension(318, 56));
        row.setPreferredSize(new Dimension(318, 56));

        JLabel nameLbl = makeLabel(name, TEXT_PRIMARY, new Font("Segoe UI Emoji", Font.BOLD, 12), 12, 8, 200, 18);
        JLabel dateLbl = makeLabel(date, TEXT_HINT, new Font("Segoe UI", Font.PLAIN, 10), 12, 28, 200, 16);

        JLabel amtLbl = makeLabel(AppUser.getInstance().getCurrencySymbol() + amount,
                ACCENT_GLOW, new Font("Segoe UI", Font.BOLD, 13), 210, 18, 96, 20);
        amtLbl.setHorizontalAlignment(SwingConstants.RIGHT);

        row.add(nameLbl);
        row.add(dateLbl);
        row.add(amtLbl);
        return row;
    }

    void openBudgetDialog() {
        String input = JOptionPane.showInputDialog(this,
                "Enter your total budget (" + AppUser.getInstance().getCurrencySymbol() + "):",
                "Set Budget", JOptionPane.PLAIN_MESSAGE);
        if (input == null || input.trim().isEmpty())
            return;
        try {
            int amount = Integer.parseInt(input.trim());
            if (amount <= 0) {
                JOptionPane.showMessageDialog(this, "Enter a number greater than 0.");
                return;
            }
            AppUser.getInstance().setTotalBudget(amount);
            refreshExpenses();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number.");
        }
    }

    void openAddExpenseDialog() {
        JDialog dialog = new JDialog(this, "Add Expense", true);
        dialog.setSize(320, 480);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(null);
        dialog.getContentPane().setBackground(BG_CARD);

        JLabel title = makeLabel("New Expense", TEXT_PRIMARY, new Font("Segoe UI", Font.BOLD, 16), 15, 15, 200, 26);
        dialog.add(title);

        dialog.add(makeLabel("Category:", TEXT_PRIMARY, FONT_BOLD, 15, 52, 150, 18));
        String[] cats = { "\uD83C\uDF5C Food", "\uD83D\uDE8C Transport", "\uD83D\uDCDA Study", "\uD83C\uDFE0 Rent",
                "\uD83D\uDC8A Health", "\uD83C\uDFAE Fun", "\uD83D\uDED2 Shopping", "\u2795 Other" };
        ButtonGroup group = new ButtonGroup();
        JRadioButton[] rbs = new JRadioButton[cats.length];
        for (int i = 0; i < cats.length; i++) {
            rbs[i] = new JRadioButton(cats[i]);
            rbs[i].setForeground(TEXT_PRIMARY);
            rbs[i].setBackground(BG_CARD);
            rbs[i].setFont(new Font("Segoe UI Emoji", Font.PLAIN, 12));
            rbs[i].setFocusPainted(false);

            int xPos;
            if (i % 2 == 0) {
                xPos = 15;
            } else {
                xPos = 165;
            }
            rbs[i].setBounds(xPos, 74 + (i / 2) * 26, 145, 24);

            group.add(rbs[i]);
            dialog.add(rbs[i]);
        }
        rbs[0].setSelected(true);

        dialog.add(makeLabel("Amount (" + AppUser.getInstance().getCurrencySymbol() + "):", TEXT_PRIMARY, FONT_BOLD, 15,
                182, 120, 20));
        JTextField amountField = makeField(15, 203, 285, 32, dialog);

        dialog.add(makeLabel("Date:", TEXT_PRIMARY, FONT_BOLD, 15, 248, 120, 18));
        JTextField dateField = makeField(15, 268, 285, 32, dialog);
        dateField.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy")));

        dialog.add(makeLabel("Description (optional):", TEXT_PRIMARY, FONT_BOLD, 15, 313, 220, 18));
        JTextField descField = makeField(15, 333, 285, 32, dialog);

        JButton addBtn = makeButton("Add Expense", 15, 382, 285, 40, ACCENT_MAIN);
        addBtn.addActionListener(e -> {
            String cat = "Other";
            for (JRadioButton rb : rbs)
                if (rb.isSelected()) {
                    cat = rb.getText();
                    break;
                }
            String amtText = amountField.getText().trim();
            if (amtText.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Please enter an amount.");
                return;
            }
            try {
                int amount = Integer.parseInt(amtText);
                if (amount <= 0)
                    throw new NumberFormatException();
                String desc = descField.getText().trim();
                AppUser.getInstance().addExpense(
                        cat + " \u2014 " + (desc.isEmpty() ? "No description" : desc),
                        amount,
                        dateField.getText().trim(),
                        desc);
                refreshExpenses();
                dialog.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Please enter a valid amount.");
            }
        });
        dialog.add(addBtn);
        dialog.setVisible(true);
    }
}
