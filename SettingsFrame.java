import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.*;

public class SettingsFrame extends BaseFrame {

    private static final String EXPENSE_FILE = "expenses.txt";

    public SettingsFrame() {
        super("Settings");
    }

    @Override
    protected int getNavIndex() { return 3; }

    @Override
    protected void buildContent() {
        buildTitle();
        buildAccountSection();
        buildPreferencesSection();
        buildDataSection();
    }

    void buildTitle() {
        JLabel title = makeLabel("Settings", TEXT_PRIMARY,
                new Font("Segoe UI", Font.BOLD, 22), 20, 26, 240, 32);
        mainPanel.add(title);

        AppUser u = AppUser.getInstance();
        JLabel sub = makeLabel("Logged in as " + u.getUsername(), TEXT_MUTED,
                new Font("Segoe UI", Font.PLAIN, 11), 20, 56, 280, 16);
        mainPanel.add(sub);
    }

    void buildAccountSection() {
        sectionHeader("ACCOUNT", 86);
        AppUser u = AppUser.getInstance();
        addItem("👤  Profile", u.getUsername(), 110, false, e -> openProfileDialog());
        addItem("🔒  Change Password", "", 162, false, e -> openChangePasswordDialog());
    }

    void buildPreferencesSection() {
        sectionHeader("PREFERENCES", 226);
        AppUser u = AppUser.getInstance();
        String ord = u.getResetDay() + (u.getResetDay()==1?"st":u.getResetDay()==2?"nd":u.getResetDay()==3?"rd":"th");
        addItem("💱  Currency",         u.getCurrency(),                          250, false, e -> openCurrencyDialog());
        addItem("📅  Monthly Reset Day","Resets on " + ord + " of month",          302, false, e -> openResetDayDialog());
    }

    void buildDataSection() {
        sectionHeader("DATA", 366);
        addItem("💾  Save Expenses to File", "Append to " + EXPENSE_FILE,  390, false, e -> saveExpensesToFile());
        addItem("📂  View Saved Expenses",   "Open expenses.txt",           442, false, e -> viewExpenseFile());
        addItem("🗑️  Clear All Data",        "",                            494, true,  e -> openClearDataDialog());
    }

    void sectionHeader(String text, int y) {
        JLabel lbl = makeLabel(text, new Color(120, 100, 180),
                new Font("Segoe UI", Font.BOLD, 11), 20, y, 300, 18);
        mainPanel.add(lbl);
    }

  
    void addItem(String title, String subtitle, int y, boolean danger, ActionListener onClick) {
        RoundedPanel row = makeCard(8, y, 320, 45, 12, BG_CARD);
        row.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JLabel titleLbl = makeLabel(title, danger ? DANGER : TEXT_PRIMARY,
                new Font("Segoe UI Emoji", Font.BOLD, 13), 14, 5, 240, 20);
        row.add(titleLbl);

        if (!subtitle.isEmpty()) {
            JLabel subLbl = makeLabel(subtitle, TEXT_HINT,
                    new Font("Segoe UI", Font.PLAIN, 10), 14, 24, 240, 16);
            row.add(subLbl);
        }

        JLabel arrow = makeLabel("›", ACCENT_LIGHT, new Font("Segoe UI", Font.BOLD, 20), 296, 10, 16, 26);
        row.add(arrow);

        row.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { row.setBackground(BG_CARD2); row.repaint(); }
            public void mouseExited(MouseEvent e)  { row.setBackground(BG_CARD);  row.repaint(); }
            public void mouseClicked(MouseEvent e) {
                onClick.actionPerformed(new ActionEvent(row, ActionEvent.ACTION_PERFORMED, "click"));
            }
        });
        mainPanel.add(row);
    }

    void saveExpensesToFile() {
        AppUser u = AppUser.getInstance();
        java.util.ArrayList<String[]> expenses = u.getExpenses();

        if (expenses.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No expenses to save yet.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        try (PrintWriter pw = new PrintWriter(new FileWriter(EXPENSE_FILE, true))) {
            pw.println("=== Saved on " +
                    LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm")) +
                    " | User: " + u.getUsername() + " ===");
            pw.println(String.format("%-25s %-30s %-12s %-20s", "DATE", "CATEGORY", "AMOUNT", "DESCRIPTION"));
            pw.println("-".repeat(90));
            for (String[] exp : expenses) {
                // exp[0]=cat/desc, exp[1]=amount, exp[2]=date, exp[3]=description
                pw.println(String.format("%-25s %-30s %-12s %-20s",
                        exp[2],
                        exp[0].length() > 28 ? exp[0].substring(0, 28) : exp[0],
                        u.getCurrencySymbol() + exp[1],
                        exp[3].isEmpty() ? "-" : exp[3]));
            }
            pw.println(String.format("%-25s %-30s %-12s", "", "TOTAL SPENT:", u.getCurrencySymbol() + u.getTotalSpent()));
            pw.println();
            pw.flush();

            JOptionPane.showMessageDialog(this,
                    expenses.size() + " expense(s) saved to '" + EXPENSE_FILE + "'!\n" +
                    "You can find it in the same folder as the app.",
                    "Saved ✓", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Failed to save file: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    void viewExpenseFile() {
        File f = new File(EXPENSE_FILE);
        if (!f.exists()) {
            JOptionPane.showMessageDialog(this,
                    "No saved expense file found.\nUse 'Save Expenses to File' first.",
                    "Not Found", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) sb.append(line).append("\n");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error reading file: " + ex.getMessage());
            return;
        }

        JDialog viewDialog = new JDialog(this, "expenses.txt", true);
        viewDialog.setSize(500, 450);
        viewDialog.setLocationRelativeTo(this);
        viewDialog.setLayout(new BorderLayout());
        viewDialog.getContentPane().setBackground(BG_CARD);

        JTextArea ta = new JTextArea(sb.toString());
        ta.setEditable(false);
        ta.setBackground(new Color(12, 10, 24));
        ta.setForeground(new Color(200, 190, 230));
        ta.setFont(new Font("Courier New", Font.PLAIN, 11));
        ta.setCaretColor(TEXT_PRIMARY);
        ta.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        JScrollPane scroll = new JScrollPane(ta);
        scroll.setBorder(null);
        viewDialog.add(scroll, BorderLayout.CENTER);

        JButton closeBtn = makeButton("Close", 0, 0, 120, 36, ACCENT_DEEP);
        closeBtn.addActionListener(e -> viewDialog.dispose());
        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnRow.setBackground(BG_CARD);
        btnRow.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 10));
        btnRow.add(closeBtn);
        viewDialog.add(btnRow, BorderLayout.SOUTH);
        viewDialog.setVisible(true);
    }

    void openProfileDialog() {
        JDialog d = createStyledDialog("Edit Profile", 300, 200);
        d.add(styledDlgLabel("Name:", 15, 20, d));
        JTextField nameField = makeField(15, 44, 260, 34, d);
        nameField.setText(AppUser.getInstance().getUsername());

        JButton save = makeButton("Save", 15, 100, 260, 38, ACCENT_MAIN);
        save.addActionListener(e -> {
            String val = nameField.getText().trim();
            if (!val.isEmpty()) AppUser.getInstance().setUsername(val);
            d.dispose();
            JOptionPane.showMessageDialog(this, "Profile updated!", "Saved", JOptionPane.INFORMATION_MESSAGE);
            refreshFrame();
        });
        d.add(save);
        d.setVisible(true);
    }

    void openChangePasswordDialog() {
        JDialog d = createStyledDialog("Change Password", 300, 250);
        d.add(styledDlgLabel("Current Password:", 15, 20, d));
        JPasswordField cur = styledPassField(15, 44, 260, 34, d);

        d.add(styledDlgLabel("New Password:", 15, 88, d));
        JPasswordField nw = styledPassField(15, 112, 260, 34, d);

        JButton save = makeButton("Update Password", 15, 164, 260, 38, ACCENT_MAIN);
        save.addActionListener(e -> {
            if (new String(cur.getPassword()).trim().isEmpty() ||
                new String(nw.getPassword()).trim().isEmpty()) {
                JOptionPane.showMessageDialog(d, "Please fill in both fields.");
                return;
            }
            if (new String(nw.getPassword()).length() < 6) {
                JOptionPane.showMessageDialog(d, "New password must be at least 6 characters.");
                return;
            }
            d.dispose();
            JOptionPane.showMessageDialog(this, "Password updated!", "Saved", JOptionPane.INFORMATION_MESSAGE);
        });
        d.add(save);
        d.setVisible(true);
    }

    void openCurrencyDialog() {
        String[] opts = { "BDT — Bangladeshi Taka (৳)", "USD — US Dollar ($)",
                "EUR — Euro (€)", "GBP — British Pound (£)", "INR — Indian Rupee (₹)" };
        String chosen = (String) JOptionPane.showInputDialog(
                this, "Select Currency:", "Currency",
                JOptionPane.PLAIN_MESSAGE, null, opts, AppUser.getInstance().getCurrency());
        if (chosen != null) { AppUser.getInstance().setCurrency(chosen); refreshFrame(); }
    }

    void openResetDayDialog() {
        String input = JOptionPane.showInputDialog(this, "Enter reset day (1–28):",
                "Monthly Reset Day", JOptionPane.PLAIN_MESSAGE);
        if (input == null || input.trim().isEmpty()) return;
        try {
            int day = Integer.parseInt(input.trim());
            if (day < 1 || day > 28) { JOptionPane.showMessageDialog(this, "Enter a day between 1 and 28."); return; }
            AppUser.getInstance().setResetDay(day);
            refreshFrame();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid number.");
        }
    }

    void openExportDialog() {
        String[] opts = { "CSV", "JSON", "Cancel" };
        int choice = JOptionPane.showOptionDialog(this, "Choose export format:", "Export Data",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, opts, opts[0]);
        if (choice == 0) exportAs("CSV");
        else if (choice == 1) exportAs("JSON");
    }

    void exportAs(String format) {
        AppUser u = AppUser.getInstance();
        String filename = "export_" + System.currentTimeMillis() + "." + format.toLowerCase();
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            if ("CSV".equals(format)) {
                pw.println("Date,Category,Amount,Description");
                for (String[] e : u.getExpenses())
                    pw.println(e[2] + "," + e[0].replace(",", ";") + "," + e[1] + "," + e[3].replace(",", ";"));
            } else {
                pw.println("[");
                java.util.ArrayList<String[]> list = u.getExpenses();
                for (int i = 0; i < list.size(); i++) {
                    String[] e = list.get(i);
                    pw.println("  {\"date\":\"" + e[2] + "\",\"category\":\"" + e[0] +
                               "\",\"amount\":" + e[1] + ",\"description\":\"" + e[3] + "\"}" +
                               (i < list.size()-1 ? "," : ""));
                }
                pw.println("]");
            }
            JOptionPane.showMessageDialog(this, "Exported to '" + filename + "'!", "Done", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Export failed: " + ex.getMessage());
        }
    }

    void openClearDataDialog() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to clear ALL data?\nThis cannot be undone.",
                "Clear All Data", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (confirm == JOptionPane.YES_OPTION) {
            AppUser.getInstance().clearAllData();
            JOptionPane.showMessageDialog(this, "All data cleared.", "Done", JOptionPane.INFORMATION_MESSAGE);
            refreshFrame();
        }
    }

    void refreshFrame() { dispose(); new SettingsFrame(); }

    JDialog createStyledDialog(String title, int w, int h) {
        JDialog d = new JDialog(this, title, true);
        d.setSize(w, h);
        d.setLocationRelativeTo(this);
        d.setLayout(null);
        d.getContentPane().setBackground(BG_CARD);
        return d;
    }

    JLabel styledDlgLabel(String text, int x, int y, JDialog d) {
        JLabel l = makeLabel(text, TEXT_PRIMARY, FONT_BOLD, x, y, 260, 18);
        d.add(l);
        return l;
    }

    JPasswordField styledPassField(int x, int y, int w, int h, JDialog d) {
        JPasswordField f = new JPasswordField();
        f.setBounds(x, y, w, h);
        f.setBackground(new Color(14, 12, 26));
        f.setForeground(TEXT_PRIMARY);
        f.setCaretColor(TEXT_PRIMARY);
        f.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(60, 50, 90), 1),
            BorderFactory.createEmptyBorder(2, 8, 2, 8)));
        d.add(f);
        return f;
    }
}