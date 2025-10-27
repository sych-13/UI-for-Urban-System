import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class CommunityImpactFrame extends JFrame {

    private MainDashboardFrame dashboard;

    public CommunityImpactFrame(MainDashboardFrame dashboard) {
        this.dashboard = dashboard;

        setTitle("UrbanBuild Connect — Community Impact");
        setSize(900, 600);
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

        JLabel lblTitle = new JLabel("COMMUNITY IMPACT", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial Black", Font.BOLD, 20));

        header.add(btnBack, BorderLayout.WEST);
        header.add(lblTitle, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);

        // ===== METRICS =====
        JPanel metricsPanel = new JPanel(new GridLayout(1, 3, 15, 15));
        metricsPanel.setBackground(grayBg);
        metricsPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        metricsPanel.add(createMetricCard("Total Reports", "120", "issues submitted"));
        metricsPanel.add(createMetricCard("Resolved Reports", "95", "successfully fixed"));
        metricsPanel.add(createMetricCard("Active Volunteers", "30", "citizens involved"));

        add(metricsPanel, BorderLayout.CENTER);

        // ===== STORIES =====
        JPanel storyPanel = new JPanel();
        storyPanel.setLayout(new BoxLayout(storyPanel, BoxLayout.Y_AXIS));
        storyPanel.setBackground(Color.WHITE);
        storyPanel.setBorder(BorderFactory.createTitledBorder("Recent Success Stories"));

        storyPanel.add(createStory("Park Cleanup Completed", "Thanks to volunteers, the Riverside Park is now clean and green."));
        storyPanel.add(Box.createVerticalStrut(10));
        storyPanel.add(createStory("New Streetlights Installed", "UrbanBuild replaced 20 faulty lights across the main avenue."));
        storyPanel.add(Box.createVerticalStrut(10));
        storyPanel.add(createStory("Community Garden Initiative", "Locals started a small urban garden project near Oak Street."));

        JScrollPane scroll = new JScrollPane(storyPanel);
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        add(scroll, BorderLayout.SOUTH);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                if (dashboard != null) dashboard.setVisible(true);
            }
        });

        setVisible(true);
    }

    private JPanel createMetricCard(String title, String number, String subtitle) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 210), 1, true),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel lblTitle = new JLabel(title, SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JLabel lblNumber = new JLabel(number, SwingConstants.CENTER);
        lblNumber.setFont(new Font("Arial Black", Font.BOLD, 28));
        lblNumber.setForeground(new Color(0, 140, 140));

        JLabel lblSubtitle = new JLabel(subtitle, SwingConstants.CENTER);
        lblSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        card.add(lblTitle, BorderLayout.NORTH);
        card.add(lblNumber, BorderLayout.CENTER);
        card.add(lblSubtitle, BorderLayout.SOUTH);
        return card;
    }

    private JPanel createStory(String title, String desc) {
        JPanel story = new JPanel(new BorderLayout());
        story.setBackground(Color.WHITE);
        story.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 15));
        JLabel lblDesc = new JLabel("<html><p style='width:700px'>" + desc + "</p></html>");
        lblDesc.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        story.add(lblTitle, BorderLayout.NORTH);
        story.add(lblDesc, BorderLayout.CENTER);
        return story;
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
