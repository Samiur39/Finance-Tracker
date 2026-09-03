import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import javax.swing.*;

public abstract class BaseFrame extends JFrame {

    public static final Color BG_DARK       = new Color(8, 8, 24);
    public static final Color BG_CARD       = new Color(22, 20, 38);
    public static final Color BG_CARD2      = new Color(28, 26, 48);
    public static final Color ACCENT_MAIN   = new Color(114, 84, 222);
    public static final Color ACCENT_DEEP   = new Color(76, 53, 191);
    public static final Color ACCENT_LIGHT  = new Color(155, 125, 255);
    public static final Color ACCENT_GLOW   = new Color(200, 170, 255);
    public static final Color NAV_BG        = new Color(14, 12, 28);
    public static final Color TEXT_PRIMARY  = Color.WHITE;
    public static final Color TEXT_MUTED    = new Color(140, 130, 170);
    public static final Color TEXT_HINT     = new Color(90, 85, 110);
    public static final Color SUCCESS       = new Color(72, 199, 142);
    public static final Color WARNING       = new Color(255, 190, 60);
    public static final Color DANGER        = new Color(255, 75, 90);

    public static final Font FONT_TITLE   = new Font("Segoe UI", Font.BOLD, 20);
    public static final Font FONT_BODY    = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_SMALL   = new Font("Segoe UI", Font.PLAIN, 11);
    public static final Font FONT_BOLD    = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font FONT_EMOJI   = new Font("Segoe UI Emoji", Font.PLAIN, 22);

    protected JPanel mainPanel;

    public BaseFrame(String title) {
        setTitle(title);
        setSize(350, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);

        mainPanel = new JPanel(null);
        mainPanel.setBackground(BG_DARK);
        mainPanel.setBounds(0, 0, 350, 700);
        add(mainPanel);

        buildContent();
        buildNavBar();
        setVisible(true);
    }

    protected abstract void buildContent();
    protected abstract int getNavIndex();

    protected void buildNavBar() {
        RoundedPanel nav = new RoundedPanel(0, NAV_BG);
        nav.setLayout(new GridLayout(1, 4));
        nav.setBounds(0, 620, 350, 60);

        String[] icons  = { "\uD83C\uDFE0", "\uD83D\uDCCA", "\uD83C\uDFAF", "\u2699\uFE0F" };
        String[] labels = { "Home", "Charts", "Goals", "Settings" };
        int myIndex = getNavIndex();

        for (int i = 0; i < 4; i++) {
            final int idx = i;
            JPanel tab = new JPanel(new BorderLayout());
            tab.setOpaque(false);
            tab.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

            JLabel iconLbl = new JLabel(icons[i], SwingConstants.CENTER);
            iconLbl.setFont(FONT_EMOJI);
            iconLbl.setForeground(idx == myIndex ? ACCENT_GLOW : TEXT_HINT);

            JLabel nameLbl = new JLabel(labels[i], SwingConstants.CENTER);
            nameLbl.setFont(new Font("Segoe UI", Font.PLAIN, 9));
            nameLbl.setForeground(idx == myIndex ? ACCENT_GLOW : TEXT_HINT);

            JPanel inner = new JPanel(new BorderLayout(0, 0));
            inner.setOpaque(false);
            inner.add(iconLbl, BorderLayout.CENTER);
            inner.add(nameLbl, BorderLayout.SOUTH);

            tab.add(inner, BorderLayout.CENTER);

            if (idx == myIndex) {
                JPanel dot = new JPanel() {
                    protected void paintComponent(Graphics g) {
                        Graphics2D g2 = (Graphics2D) g;
                        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                        g2.setColor(ACCENT_GLOW);
                        g2.fillOval(getWidth()/2 - 3, 2, 6, 6);
                    }
                };
                dot.setOpaque(false);
                dot.setPreferredSize(new Dimension(350/4, 10));
                tab.add(dot, BorderLayout.NORTH);
            }

            tab.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    navigateTo(idx);
                }
                public void mouseEntered(MouseEvent e) {
                    if (idx != myIndex) iconLbl.setForeground(TEXT_MUTED);
                }
                public void mouseExited(MouseEvent e) {
                    if (idx != myIndex) iconLbl.setForeground(TEXT_HINT);
                }
            });

            nav.add(tab);
        }

        mainPanel.add(nav);
    }

    private void navigateTo(int idx) {
        if (idx == getNavIndex()) return;
        dispose();
        switch (idx) {
            case 0: new HomeFrame();     break;
            case 1: new PieChartFrame(); break;
            case 2: new GoalFrame();     break;
            case 3: new SettingsFrame(); break;
        }
    }

    protected RoundedPanel makeCard(int x, int y, int w, int h, int radius, Color bg) {
        RoundedPanel p = new RoundedPanel(radius, bg);
        p.setLayout(null);
        p.setBounds(x, y, w, h);
        return p;
    }

    protected JLabel makeLabel(String text, Color fg, Font font, int x, int y, int w, int h) {
        JLabel l = new JLabel(text);
        l.setForeground(fg);
        l.setFont(font);
        l.setBounds(x, y, w, h);
        return l;
    }

    protected JTextField makeField(int x, int y, int w, int h, Container parent) {
        JTextField f = new JTextField();
        f.setBounds(x, y, w, h);
        f.setBackground(new Color(14, 12, 26));
        f.setForeground(TEXT_PRIMARY);
        f.setCaretColor(TEXT_PRIMARY);
        f.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(60, 50, 90), 1),
            BorderFactory.createEmptyBorder(2, 8, 2, 8)
        ));
        f.setFont(FONT_BODY);
        parent.add(f);
        return f;
    }

    protected JButton makeButton(String text, int x, int y, int w, int h, Color bg) {
        JButton b = new JButton(text);
        b.setBounds(x, y, w, h);
        b.setBackground(bg);
        b.setForeground(TEXT_PRIMARY);
        b.setFont(FONT_BOLD);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    public static class RoundedPanel extends JPanel {
        private final int radius;
        private Color bg;

        public RoundedPanel(int radius, Color bg) {
            this.radius = radius;
            this.bg = bg;
            setOpaque(false);
        }

        @Override
        public void setBackground(Color c) { this.bg = c; repaint(); }

        @Override
        public Color getBackground() { return bg != null ? bg : super.getBackground(); }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(bg != null ? bg : Color.DARK_GRAY);
            if (radius > 0)
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), radius, radius));
            else
                g2.fillRect(0, 0, getWidth(), getHeight());
            g2.dispose();
            super.paintComponent(g);
        }
    }
}
