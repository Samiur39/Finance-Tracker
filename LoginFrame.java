import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class LoginFrame extends JFrame {

    private static final String DEMO_USER = "Samiur";
    private static final String DEMO_PASS = "1234";

    public LoginFrame() {
        setTitle("Student Finance Tracker — Login");
        setSize(350, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);

        JPanel bg = new JPanel(null) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                g.setColor(new Color(8, 8, 24));
                g.fillRect(0, 0, getWidth(), getHeight());

                g.setColor(new Color(114, 84, 222, 60));
                g.fillOval(-60, -60, 300, 300);

                g.setColor(new Color(76, 53, 191, 40));
                g.fillOval(100, 450, 350, 350);
            }
        };
        bg.setBounds(0, 0, 350, 700);
        add(bg);

        JLabel logo = new JLabel("💰", SwingConstants.CENTER);
        logo.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 52));
        logo.setBounds(100, 70, 150, 70);
        bg.add(logo);

        JLabel appName = new JLabel("FinTrack", SwingConstants.CENTER);
        appName.setFont(new Font("Segoe UI", Font.BOLD, 28));
        appName.setForeground(Color.WHITE);
        appName.setBounds(80, 148, 190, 36);
        bg.add(appName);

        JLabel tagline = new JLabel("Student Finance Tracker", SwingConstants.CENTER);
        tagline.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tagline.setForeground(new Color(155, 125, 255));
        tagline.setBounds(60, 185, 230, 20);
        bg.add(tagline);

        BaseFrame.RoundedPanel card = new BaseFrame.RoundedPanel(20, new Color(22, 20, 40, 240));
        card.setLayout(null);
        card.setBounds(20, 240, 300, 300);
        bg.add(card);

        JLabel loginTitle = new JLabel("Welcome");
        loginTitle.setFont(new Font("Segoe UI", Font.BOLD, 17));
        loginTitle.setForeground(Color.WHITE);
        loginTitle.setBounds(20, 20, 260, 26);
        card.add(loginTitle);

        JLabel hint = new JLabel("Demo: user = Samiur, pass = 1234");
        hint.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        hint.setForeground(new Color(120, 110, 150));
        hint.setBounds(20, 48, 260, 16);
        card.add(hint);

        JLabel userLbl = new JLabel("Username");
        userLbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        userLbl.setForeground(new Color(180, 165, 220));
        userLbl.setBounds(20, 78, 200, 18);
        card.add(userLbl);

        JTextField userField = new JTextField();
        styleInput(userField);
        userField.setBounds(20, 98, 260, 38);
        card.add(userField);

        JLabel passLbl = new JLabel("Password");
        passLbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        passLbl.setForeground(new Color(180, 165, 220));
        passLbl.setBounds(20, 148, 200, 18);
        card.add(passLbl);

        JPasswordField passField = new JPasswordField();
        styleInput(passField);
        passField.setBounds(20, 168, 260, 38);
        card.add(passField);

        JLabel errorLbl = new JLabel("", SwingConstants.CENTER);
        errorLbl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        errorLbl.setForeground(new Color(255, 80, 80));
        errorLbl.setBounds(20, 212, 260, 18);
        card.add(errorLbl);

        JButton loginBtn = new JButton("Sign In");
        loginBtn.setBounds(20, 236, 260, 42);
        loginBtn.setBackground(new Color(114, 84, 222));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        loginBtn.setFocusPainted(false);
        loginBtn.setBorderPainted(false);
        loginBtn.setOpaque(true);
        loginBtn.setBounds(20, 236, 260, 42);
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        loginBtn.setFocusPainted(false);
        loginBtn.setBorderPainted(false);
        loginBtn.setContentAreaFilled(false);
        loginBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        card.add(loginBtn);

        JLabel guestLbl = new JLabel("Continue as Guest →", SwingConstants.CENTER);
        guestLbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        guestLbl.setForeground(new Color(130, 115, 175));
        guestLbl.setBounds(75, 560, 200, 22);
        guestLbl.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        bg.add(guestLbl);

        Runnable doLogin = () -> {
            String user = userField.getText().trim();
            String pass = new String(passField.getPassword()).trim();

            if (user.isEmpty() || pass.isEmpty()) {
                errorLbl.setText("Please fill in both fields.");
                return;
            }
            if (!user.equalsIgnoreCase(DEMO_USER) || !pass.equals(DEMO_PASS)) {
                errorLbl.setText("Invalid credentials. Try again.");
                passField.setText("");
                return;
            }
            AppUser.getInstance().setUsername(user);
            dispose();
            new HomeFrame();
        };

        loginBtn.addActionListener(e -> doLogin.run());

        passField.addActionListener(e -> doLogin.run());

        guestLbl.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                String name = userField.getText().trim();
                AppUser.getInstance().setUsername(name.isEmpty() ? "Student" : name);
                dispose();
                new HomeFrame();
            }

            public void mouseEntered(MouseEvent e) {
                guestLbl.setForeground(Color.WHITE);
            }

            public void mouseExited(MouseEvent e) {
                guestLbl.setForeground(new Color(130, 115, 175));
            }
        });

        setVisible(true);
    }

    private void styleInput(JTextField f) {
        f.setBackground(new Color(14, 12, 28));
        f.setForeground(Color.WHITE);
        f.setCaretColor(Color.WHITE);
        f.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(70, 55, 110), 1),
                BorderFactory.createEmptyBorder(4, 10, 4, 10)));
    }

}
