import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MainDashboardFrame extends JFrame {

    public MainDashboardFrame() {
        setTitle("Urban Connect — Dashboard");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ======= COLOR THEME =======
        Color teal = new Color(0, 140, 140);
        Color tealDark = new Color(0, 110, 110);
        Color grayBg = new Color(245, 245, 245);
        Color panelGray = new Color(220, 220, 220);

        // ======= HEADER =======
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(panelGray);
        headerPanel.setPreferredSize(new Dimension(1000, 60));

        JLabel lblTitle = new JLabel("URBAN CONNECT", SwingConstants.LEFT);
        lblTitle.setFont(new Font("Arial Black", Font.BOLD, 26));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 10));

        headerPanel.add(lblTitle, BorderLayout.WEST);
        add(headerPanel, BorderLayout.NORTH);

        // ======= SIDE MENU =======
        JPanel sideMenu = new JPanel();
        sideMenu.setLayout(new BoxLayout(sideMenu, BoxLayout.Y_AXIS));
        sideMenu.setBackground(teal);
        sideMenu.setPreferredSize(new Dimension(180, 0));
        sideMenu.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        // Add menu buttons
        JButton btnDashboard = createMenuButton("DASHBOARD", tealDark);
        JButton btnReport = createMenuButton("REPORT", tealDark);
        JButton btnNotif = createMenuButton("NOTIFICATION", tealDark);
        JButton btnTracker = createMenuButton("TRACKER", tealDark);
        JButton btnCommunity = createMenuButton("COMMUNITY", tealDark);
        JButton btnLogout = createMenuButton("LOG OUT", Color.DARK_GRAY);
        btnLogout.setForeground(Color.WHITE);

        sideMenu.add(btnDashboard);
        sideMenu.add(Box.createVerticalStrut(10));
        sideMenu.add(btnReport);
        sideMenu.add(Box.createVerticalStrut(10));
        sideMenu.add(btnNotif);
        sideMenu.add(Box.createVerticalStrut(10));
        sideMenu.add(btnTracker);
        sideMenu.add(Box.createVerticalStrut(10));
        sideMenu.add(btnCommunity);
        sideMenu.add(Box.createVerticalGlue());
        sideMenu.add(btnLogout);
        add(sideMenu, BorderLayout.WEST);

        // ======= MAIN CONTENT =======
        JPanel mainContent = new JPanel(new GridLayout(2, 2, 20, 20));
        mainContent.setBackground(grayBg);
        mainContent.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        mainContent.add(createContentCard("Report Issue"));
        mainContent.add(createContentCard("Tracker"));
        mainContent.add(createContentCard("Community Impact"));
        mainContent.add(createContentCard("Notification"));
        add(mainContent, BorderLayout.CENTER);

        // ======= EVENT HANDLER =======
        btnReport.addActionListener((ActionEvent e) -> {
            // Open report form without closing dashboard permanently
            ReportFrame reportFrame = new ReportFrame(this);
            reportFrame.setVisible(true);
            this.setVisible(false); // hide dashboard temporarily while report window is open
        });
        btnTracker.addActionListener(e -> {
            new TrackerFrame(this);
            setVisible(false);
        });

        btnNotif.addActionListener(e -> {
            new NotificationFrame(this);
            setVisible(false);
        });

        btnCommunity.addActionListener(e -> {
            new CommunityImpactFrame(this);
            setVisible(false);
        });

        btnLogout.addActionListener((ActionEvent e) -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to log out?",
                    "Confirm Logout", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
                // Redirect to login frame if needed
            }
        });

        setVisible(true);
    }

    // ===== HELPER: Create a styled menu button =====
    private JButton createMenuButton(String text, Color hoverColor) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(0, 128, 128));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setMaximumSize(new Dimension(160, 40));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        // Hover effect
        btn.addChangeListener(e -> {
            if (btn.getModel().isRollover())
                btn.setBackground(hoverColor);
            else
                btn.setBackground(new Color(0, 128, 128));
        });
        return btn;
    }

    // ===== HELPER: Create a card-like panel =====
    private JPanel createContentCard(String title) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1, true),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));

        JLabel lblTitle = new JLabel(title, SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(5, 5, 10, 5));

        JPanel innerBox = new JPanel();
        innerBox.setPreferredSize(new Dimension(200, 150));
        innerBox.setBackground(new Color(240, 240, 240));
        innerBox.setBorder(BorderFactory.createLineBorder(new Color(210, 210, 210)));

        card.add(lblTitle, BorderLayout.NORTH);
        card.add(innerBox, BorderLayout.CENTER);
        return card;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainDashboardFrame::new);
    }
}
