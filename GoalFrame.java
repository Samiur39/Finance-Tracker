import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class GoalFrame extends BaseFrame {

    private JProgressBar goalBar;
    private JLabel goalAmountLbl, goalPctLbl, goalBarLabel;

    public GoalFrame() {
        super("Savings Goals");
    }

    @Override
    protected int getNavIndex() { return 2; }

    @Override
    protected void buildContent() {
        buildTitle();
        buildSummaryCard();
        buildGoalCard();
        buildAddButton();
        buildGoalHistory();
    }

    void buildTitle() {
        JLabel title = makeLabel("Saving Goals", TEXT_PRIMARY,
                new Font("Segoe UI", Font.BOLD, 20), 20, 30, 240, 28);
        mainPanel.add(title);

        JLabel sub = makeLabel("Build Your Own Future...", TEXT_MUTED,
                new Font("Segoe UI", Font.PLAIN, 12), 20, 58, 280, 18);
        mainPanel.add(sub);
    }

    void buildSummaryCard() {
        // Gradient top summary
        JPanel card = new JPanel(null) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                java.awt.GradientPaint gp = new java.awt.GradientPaint(
                        0, 0, new Color(55, 38, 120),
                        getWidth(), getHeight(), new Color(80, 55, 165));
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
                g2.setColor(new Color(255, 255, 255, 12));
                g2.fillOval(200, -20, 150, 150);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBounds(15, 88, 320, 100);

        AppUser u = AppUser.getInstance();
        String sym = u.getCurrencySymbol();
        int saved = u.getTotalSaved();
        int goal  = u.getSavingGoal();
        int pct   = goal > 0 ? Math.min((saved * 100) / goal, 100) : 0;

        JLabel savedTitle = makeLabel("Total Saved", new Color(200, 185, 235),
                new Font("Segoe UI", Font.PLAIN, 12), 16, 14, 200, 16);
        card.add(savedTitle);

        JLabel savedAmt = makeLabel(sym + saved, TEXT_PRIMARY,
                new Font("Segoe UI", Font.BOLD, 28), 16, 30, 250, 38);
        card.add(savedAmt);

        RoundedPanel badge = makeCard(230, 16, 76, 26, 8, new Color(0, 0, 0, 60));
        JLabel badgeLbl = makeLabel("Goal: " + sym + goal, new Color(210, 200, 240),
                new Font("Segoe UI", Font.PLAIN, 10), 6, 6, 66, 14);
        badge.add(badgeLbl);
        card.add(badge);

        JProgressBar miniBar = new JProgressBar(0, 100);
        miniBar.setValue(pct);
        miniBar.setBounds(16, 78, 288, 6);
        miniBar.setForeground(SUCCESS);
        miniBar.setBackground(new Color(30, 25, 60));
        miniBar.setBorderPainted(false);
        card.add(miniBar);

        mainPanel.add(card);
    }

    void buildGoalCard() {
        AppUser u = AppUser.getInstance();
        String sym = u.getCurrencySymbol();
        int saved = u.getTotalSaved();
        int goal  = u.getSavingGoal();
        int pct   = goal > 0 ? Math.min((saved * 100) / goal, 100) : 0;

        RoundedPanel card = makeCard(15, 206, 320, 130, 16, BG_CARD);

        JLabel icon = makeLabel("\uD83C\uDF93", TEXT_PRIMARY,
                new Font("Segoe UI Emoji", Font.PLAIN, 26), 14, 12, 40, 36);
        card.add(icon);

        JLabel cardTitle = makeLabel("Tuition Fee Goal", TEXT_PRIMARY,
                new Font("Segoe UI", Font.BOLD, 14), 58, 14, 180, 20);
        card.add(cardTitle);

        JButton editBtn = makeButton("Edit", 258, 14, 50, 22, ACCENT_DEEP);
        editBtn.setFont(new Font("Segoe UI", Font.BOLD, 10));
        editBtn.addActionListener(e -> editGoalDialog());
        card.add(editBtn);

        goalAmountLbl = makeLabel(sym + saved + " / " + goal, TEXT_MUTED,
                new Font("Segoe UI", Font.PLAIN, 11), 58, 34, 200, 16);
        card.add(goalAmountLbl);

        goalPctLbl = makeLabel("Completed " + pct + "%", new Color(170, 160, 210),
                new Font("Segoe UI", Font.PLAIN, 10), 14, 64, 200, 14);
        card.add(goalPctLbl);

        goalBar = new JProgressBar(0, 100);
        goalBar.setValue(pct);
        goalBar.setBounds(14, 82, 290, 10);
        goalBar.setForeground(pct < 50 ? ACCENT_LIGHT : pct < 80 ? WARNING : SUCCESS);
        goalBar.setBackground(new Color(35, 30, 55));
        goalBar.setBorderPainted(false);
        card.add(goalBar);

        JLabel remainLbl = makeLabel(sym + Math.max(goal - saved, 0) + " remaining",
                TEXT_HINT, new Font("Segoe UI", Font.PLAIN, 10), 14, 100, 200, 14);
        card.add(remainLbl);

        mainPanel.add(card);
    }

    void buildAddButton() {
        RoundedPanel btn = makeCard(15, 352, 320, 52, 14, BG_CARD);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        RoundedPanel plusIcon = makeCard(10, 8, 36, 36, 10, ACCENT_MAIN);
        JLabel plus = makeLabel("+", TEXT_PRIMARY, new Font("Arial", Font.BOLD, 22), 7, -2, 22, 38);
        plus.setHorizontalAlignment(SwingConstants.CENTER);
        plusIcon.add(plus);

        JLabel tapLbl = makeLabel("  Tap to add a saving...", TEXT_HINT, FONT_BODY, 54, 16, 240, 20);
        btn.add(plusIcon);
        btn.add(tapLbl);

        btn.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { openAddSavingDialog(); }
            public void mouseEntered(MouseEvent e) { btn.setBackground(BG_CARD2); btn.repaint(); }
            public void mouseExited(MouseEvent e)  { btn.setBackground(BG_CARD);  btn.repaint(); }
        });

        mainPanel.add(btn);
    }

    void buildGoalHistory() {
        JLabel histTitle = makeLabel("Saving Tips", TEXT_MUTED,
                new Font("Segoe UI", Font.BOLD, 12), 15, 420, 200, 18);
        mainPanel.add(histTitle);

        String[][] tips = {
            { "☕", "Skip daily coffee",    "Save ~৳100/day" },
            { "🍱", "Cook your own meals",  "Save ~৳300/week" },
            { "📱", "Review subscriptions", "Potential savings" },
        };

        int y = 444;
        for (String[] tip : tips) {
            RoundedPanel row = makeCard(15, y, 320, 48, 12, BG_CARD);
            JLabel emojiLbl = makeLabel(tip[0], TEXT_PRIMARY, new Font("Segoe UI Emoji", Font.PLAIN, 20), 12, 12, 30, 26);
            JLabel nameLbl  = makeLabel(tip[1], TEXT_PRIMARY, new Font("Segoe UI", Font.BOLD, 12), 50, 8, 180, 18);
            JLabel saveLbl  = makeLabel(tip[2], SUCCESS, new Font("Segoe UI", Font.PLAIN, 10), 50, 26, 180, 16);
            row.add(emojiLbl);
            row.add(nameLbl);
            row.add(saveLbl);
            mainPanel.add(row);
            y += 56;
        }
    }

    void openAddSavingDialog() {
        String input = JOptionPane.showInputDialog(this,
                "Enter saving amount (" + AppUser.getInstance().getCurrencySymbol() + "):",
                "Add Saving", JOptionPane.PLAIN_MESSAGE);
        if (input == null || input.trim().isEmpty()) return;
        try {
            int amount = Integer.parseInt(input.trim());
            if (amount <= 0) { JOptionPane.showMessageDialog(this, "Enter amount greater than zero."); return; }
            AppUser.getInstance().addSaving(amount);
            dispose();
            new GoalFrame();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Enter a valid number only.");
        }
    }

    void editGoalDialog() {
        String input = JOptionPane.showInputDialog(this,
                "Enter new savings goal amount:",
                String.valueOf(AppUser.getInstance().getSavingGoal()));
        if (input == null || input.trim().isEmpty()) return;
        try {
            int goal = Integer.parseInt(input.trim());
            if (goal <= 0) { JOptionPane.showMessageDialog(this, "Goal must be greater than 0."); return; }
            AppUser.getInstance().setSavingGoal(goal);
            dispose();
            new GoalFrame();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Enter a valid number.");
        }
    }
}
