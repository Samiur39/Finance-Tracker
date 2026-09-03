import java.awt.*;
import java.util.*;
import javax.swing.*;

public class PieChartFrame extends BaseFrame {

    private static final Color[] SLICE_COLORS = {
        new Color(110, 86, 207),
        new Color(52, 199, 142),
        new Color(90, 180, 230),
        new Color(230, 165, 50),
        new Color(220, 80, 120),
        new Color(160, 100, 240),
        new Color(70, 200, 170),
        new Color(240, 130, 60),
    };

    public PieChartFrame() {
        super("Spending Breakdown");
    }

    @Override
    protected int getNavIndex() { return 1; }

    @Override
    protected void buildContent() {
        buildTitleBar();
        buildChartCard();
        buildExpenseList();
    }

    void buildTitleBar() {
        JLabel title = makeLabel("Spending Breakdown", TEXT_PRIMARY,
                new Font("Segoe UI", Font.BOLD, 18), 20, 28, 250, 28);
        mainPanel.add(title);

        JLabel sub = makeLabel("Based on your recorded expenses", TEXT_MUTED,
                new Font("Segoe UI", Font.PLAIN, 11), 20, 56, 280, 16);
        mainPanel.add(sub);
    }

    void buildChartCard() {
        JPanel card = new JPanel(null) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(76, 53, 191),
                        getWidth(), getHeight(), new Color(114, 84, 222));
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                // subtle sheen
                g2.setColor(new Color(255, 255, 255, 15));
                g2.fillOval(180, -30, 180, 180);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBounds(15, 84, 320, 240);

        // Donut chart
        DonutChart chart = new DonutChart();
        chart.setBounds(30, 20, 200, 200);
        card.add(chart);

        // Legend on right
        buildLegend(card);

        mainPanel.add(card);
    }

    void buildLegend(JPanel card) {
        Map<String, Integer> totals = AppUser.getInstance().getTotalCategory();
        int total = AppUser.getInstance().getTotalSpent();
        if (total == 0) total = 1;

        int y = 30;
        int colorIdx = 0;
        for (Map.Entry<String, Integer> entry : totals.entrySet()) {
            if (y > 190) break;
            String name   = entry.getKey();
            int    amount = entry.getValue();
            int    pct    = (amount * 100) / total;
            Color  col    = SLICE_COLORS[colorIdx % SLICE_COLORS.length];
            colorIdx++;

            JPanel dot = new JPanel() {
                protected void paintComponent(Graphics g) {
                    g.setColor(col);
                    g.fillOval(0, 2, 8, 8);
                }
            };
            dot.setOpaque(false);
            dot.setBounds(235, y + 2, 10, 12);
            card.add(dot);

            JLabel lbl = makeLabel(name, TEXT_PRIMARY, new Font("Segoe UI", Font.BOLD, 10), 248, y, 65, 14);
            JLabel pctLbl = makeLabel(pct + "%", new Color(210, 200, 240), new Font("Segoe UI", Font.PLAIN, 9), 248, y + 14, 65, 12);
            card.add(lbl);
            card.add(pctLbl);
            y += 32;
        }

        if (totals.isEmpty()) {
            JLabel noData = makeLabel("No data yet", new Color(200, 190, 220),
                    new Font("Segoe UI", Font.ITALIC, 11), 235, 100, 75, 18);
            card.add(noData);
        }
    }

    void buildExpenseList() {
        JLabel listTitle = makeLabel("Category Breakdown", TEXT_MUTED,
                new Font("Segoe UI", Font.BOLD, 12), 15, 338, 200, 18);
        mainPanel.add(listTitle);

        Map<String, Integer> totals = AppUser.getInstance().getTotalCategory();
        int total = AppUser.getInstance().getTotalSpent();
        String sym = AppUser.getInstance().getCurrencySymbol();

        if (totals.isEmpty()) {
            JLabel empty = makeLabel("Add expenses from the Home screen to see breakdown.",
                    TEXT_HINT, new Font("Segoe UI", Font.ITALIC, 11), 20, 365, 310, 40);
            mainPanel.add(empty);
            return;
        }

        int y = 360;
        int colorIdx = 0;
        for (Map.Entry<String, Integer> entry : totals.entrySet()) {
            if (y > 580) break;
            addRow(entry.getKey(), entry.getValue(), total > 0 ? (entry.getValue() * 100) / total : 0,
                    sym + entry.getValue(), y, SLICE_COLORS[colorIdx % SLICE_COLORS.length]);
            y += 50;
            colorIdx++;
        }
    }

    void addRow(String name, int amount, int pct, String amtText, int y, Color color) {
        RoundedPanel row = makeCard(15, y, 320, 44, 12, BG_CARD);

        JPanel dot = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(color);
                g2.fillOval(0, 3, 10, 10);
                g2.dispose();
            }
        };
        dot.setOpaque(false);
        dot.setBounds(12, 17, 14, 16);
        row.add(dot);

        JLabel nameLbl = makeLabel(name, TEXT_PRIMARY, new Font("Segoe UI", Font.BOLD, 13), 30, 13, 120, 18);
        JLabel pctLbl  = makeLabel(pct + "%", TEXT_MUTED, new Font("Segoe UI", Font.PLAIN, 12), 160, 13, 50, 18);
        JLabel amtLbl  = makeLabel(amtText, ACCENT_GLOW, new Font("Segoe UI", Font.BOLD, 13), 230, 13, 80, 18);
        amtLbl.setHorizontalAlignment(SwingConstants.RIGHT);

        JProgressBar bar = new JProgressBar(0, 100);
        bar.setValue(pct);
        bar.setBounds(30, 30, 270, 4);
        bar.setForeground(color);
        bar.setBackground(new Color(40, 35, 60));
        bar.setBorderPainted(false);

        row.add(nameLbl);
        row.add(pctLbl);
        row.add(amtLbl);
        row.add(bar);
        mainPanel.add(row);
    }

    class DonutChart extends JPanel {

        DonutChart() { setOpaque(false); }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            Map<String, Integer> totals = AppUser.getInstance().getTotalCategory();
            int total = AppUser.getInstance().getTotalSpent();
            String sym = AppUser.getInstance().getCurrencySymbol();

            int cx = getWidth() / 2, cy = getHeight() / 2;
            int outerR = Math.min(cx, cy) - 8;
            int innerR = (int)(outerR * 0.52);

            if (totals.isEmpty() || total == 0) {
                g2.setColor(new Color(50, 45, 75));
                g2.setStroke(new BasicStroke(outerR - innerR, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER));
                g2.drawOval(cx - (outerR + innerR)/2, cy - (outerR + innerR)/2,
                        outerR + innerR, outerR + innerR);

                g2.setColor(new Color(120, 110, 150));
                g2.setFont(new Font("Segoe UI", Font.BOLD, 11));
                FontMetrics fm = g2.getFontMetrics();
                String msg = "No data";
                g2.drawString(msg, cx - fm.stringWidth(msg)/2, cy + 4);
                g2.dispose();
                return;
            }

            int startAngle = -90;
            int colorIdx   = 0;
            for (Map.Entry<String, Integer> entry : totals.entrySet()) {
                int sweep = (int) Math.round((entry.getValue() * 360.0) / total);
                Color col = SLICE_COLORS[colorIdx % SLICE_COLORS.length];

                g2.setColor(col);
                g2.fillArc(cx - outerR, cy - outerR, outerR * 2, outerR * 2, startAngle, sweep);

                startAngle += sweep;
                colorIdx++;
            }

            g2.setColor(new Color(76, 53, 191)); // matches card gradient start
            g2.fillOval(cx - innerR, cy - innerR, innerR * 2, innerR * 2);

            // Center text
            g2.setColor(TEXT_PRIMARY);
            g2.setFont(new Font("Segoe UI", Font.BOLD, 13));
            String totalText = sym + total;
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(totalText, cx - fm.stringWidth(totalText)/2, cy + 2);

            g2.setColor(new Color(200, 190, 230));
            g2.setFont(new Font("Segoe UI", Font.PLAIN, 9));
            String subText = "total";
            FontMetrics fm2 = g2.getFontMetrics();
            g2.drawString(subText, cx - fm2.stringWidth(subText)/2, cy + 14);

            g2.dispose();
        }
    }
}
