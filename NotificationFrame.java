import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class NotificationFrame extends JFrame {

    private MainDashboardFrame dashboard;

    public NotificationFrame(MainDashboardFrame dashboard) {
        this.dashboard = dashboard;

        setTitle("UrbanBuild Connect — Notifications");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        Color teal = new Color(0, 140, 140);
        Color grayBg = new Color(245, 245, 245);

        // ===== HEADER =====
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(grayBg);
        header.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JButton btnBack = new JButton("← Back");
        styleButton(btnBack, teal, Color.WHITE);
        btnBack.addActionListener(e -> {
            if (dashboard != null) dashboard.setVisible(true);
            dispose();
        });

        JLabel lblTitle = new JLabel("NOTIFICATIONS", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial Black", Font.BOLD, 20));

        header.add(btnBack, BorderLayout.WEST);
        header.add(lblTitle, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);

        // ===== NOTIFICATION LIST =====
        JPanel notifPanel = new JPanel();
        notifPanel.setLayout(new BoxLayout(notifPanel, BoxLayout.Y_AXIS));
        notifPanel.setBackground(Color.WHITE);
        notifPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        notifPanel.add(createNotifCard("System Update", "Scheduled maintenance on October 30, 2025."));
        notifPanel.add(Box.createVerticalStrut(15));
        notifPanel.add(createNotifCard("Community Cleanup Drive", "Join us this Sunday at Riverside Park!"));
        notifPanel.add(Box.createVerticalStrut(15));
        notifPanel.add(createNotifCard("Your Report #RPT-002 was Resolved", "The road repair on Elm Ave is now complete."));

        JScrollPane scroll = new JScrollPane(notifPanel);
        add(scroll, BorderLayout.CENTER);

        // ===== WINDOW LISTENER =====
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                if (dashboard != null) dashboard.setVisible(true);
            }
        });

        setVisible(true);
    }

    private JPanel createNotifCard(String title, String message) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(new Color(245, 250, 250));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 210), 1, true),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        JLabel lblMsg = new JLabel("<html><p style='width:400px'>" + message + "</p></html>");
        lblMsg.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        card.add(lblTitle, BorderLayout.NORTH);
        card.add(lblMsg, BorderLayout.CENTER);
        return card;
    }

    private void styleButton(JButton btn, Color bg, Color fg) {
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
    }
}
