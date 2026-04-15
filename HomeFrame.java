import java.awt.*;
import javax.swing.*;

public class HomeFrame extends JFrame {

    HomeFrame() {

        // Frame setup
        setTitle("Student Finance Tracker");
        setSize(325, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null); // IMPORTANT for custom positioning
        getContentPane().setBackground(new Color(15, 14, 23));

        // ================= HEADER PANEL =================
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new GridLayout(3, 1));
        headerPanel.setBackground(new Color(152, 128,237));
        headerPanel.setBounds(15, 10, 280, 60);

        JLabel greeting = new JLabel("Good Morning,");
        greeting.setForeground(Color.WHITE);
        greeting.setFont(new Font("Arial", Font.PLAIN, 12));

        JLabel name = new JLabel("Samiur 👋");
        name.setFont(new Font("Arial", Font.BOLD, 18));
        name.setForeground(Color.WHITE);

        headerPanel.add(greeting);
        headerPanel.add(name);

        add(headerPanel);

        // ================= BUDGET PANEL =================
        GradientPanel budgetPanel = new GradientPanel();
        budgetPanel.setLayout(null);
        budgetPanel.setBounds(10, 80, 290, 170);

        // Title
        JLabel title = new JLabel("Total Budget");
        title.setForeground(new Color(220, 220, 220));
        title.setBounds(15, 10, 150, 20);

        // Amount
        JLabel amount = new JLabel("৳12,000");
        amount.setFont(new Font("Arial", Font.BOLD, 26));
        amount.setForeground(Color.WHITE);
        amount.setBounds(15, 35, 200, 30);

        // Spent Panel
        JPanel spentPanel = new JPanel();
        spentPanel.setBackground(new Color(0, 0, 0, 80));
        spentPanel.setBounds(15, 90, 120, 50);
        spentPanel.setLayout(new GridLayout(2, 1));

        JLabel spentText = new JLabel("Spent");
        spentText.setForeground(Color.LIGHT_GRAY);

        JLabel spentAmount = new JLabel("৳4,320");
        spentAmount.setForeground(Color.WHITE);

        spentPanel.add(spentText);
        spentPanel.add(spentAmount);

        // Remaining Panel
        JPanel remainPanel = new JPanel();
        remainPanel.setBackground(new Color(0, 0, 0, 80));
        remainPanel.setBounds(150, 90, 120, 50);
        remainPanel.setLayout(new GridLayout(2, 1));

        JLabel remainText = new JLabel("Remaining");
        remainText.setForeground(Color.LIGHT_GRAY);

        JLabel remainAmount = new JLabel("৳7,680");
        remainAmount.setForeground(Color.WHITE);

        remainPanel.add(remainText);
        remainPanel.add(remainAmount);

        // Add to budget panel
        budgetPanel.add(title);
        budgetPanel.add(amount);
        budgetPanel.add(spentPanel);
        budgetPanel.add(remainPanel);

        add(budgetPanel);

        // ================= PROGRESS BAR =================

        JPanel progressLabelPanel = new JPanel();
        progressLabelPanel.setLayout(new BorderLayout());
        progressLabelPanel.setBackground(new Color(15, 14, 23));
        progressLabelPanel.setBounds(15, 260, 280, 20);

        JLabel spentLabel = new JLabel("Spent 36%");
        spentLabel.setForeground(new Color(150, 150, 150));
        spentLabel.setFont(new Font("Arial", Font.PLAIN, 10));

        JLabel leftLabel = new JLabel("Budget left 64%");
        leftLabel.setForeground(new Color(150, 150, 150));
        leftLabel.setFont(new Font("Arial", Font.PLAIN, 10));

        progressLabelPanel.add(spentLabel, BorderLayout.WEST);
        progressLabelPanel.add(leftLabel, BorderLayout.EAST);

        JProgressBar progressBar = new JProgressBar();
        progressBar.setBounds(15, 285, 280, 8);
        progressBar.setValue(36);
        progressBar.setStringPainted(false);
        progressBar.setForeground(new Color(155, 125, 255));
        progressBar.setBackground(new Color(40, 40, 60));
        progressBar.setBorderPainted(false);

        add(progressLabelPanel);
        add(progressBar);

        // Show frame
        setVisible(true);
    }

    // ================= CUSTOM GRADIENT PANEL =================
    class GradientPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g;

            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            // Gradient background
            GradientPaint gp = new GradientPaint(
                    0, 0, new Color(76, 53, 191),
                    getWidth(), getHeight(), new Color(155, 125, 255)
            );

            g2.setPaint(gp);

            // Rounded rectangle
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);

            // Light circle effect
            g2.setColor(new Color(255, 255, 255, 40));
            g2.fillOval(getWidth() - 120, -40, 150, 150);
        }
    }
}