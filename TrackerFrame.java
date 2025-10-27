import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class TrackerFrame extends JFrame {

    private MainDashboardFrame dashboard;

    public TrackerFrame(MainDashboardFrame dashboard) {
        this.dashboard = dashboard;

        setTitle("UrbanBuild Connect — Tracker");
        setSize(900, 650);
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

        JLabel lblTitle = new JLabel("REPORT TRACKER", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial Black", Font.BOLD, 20));

        header.add(btnBack, BorderLayout.WEST);
        header.add(lblTitle, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);

        // ===== TABLE AREA =====
        String[] columns = {"Report ID", "Title", "Category", "Location", "Status", "Date Submitted"};
        Object[][] data = {
                {"RPT-001", "Broken Streetlight", "Electricity", "Maple St", "In Progress", "2025-10-20"},
                {"RPT-002", "Pothole", "Road", "Elm Ave", "Resolved", "2025-10-19"},
                {"RPT-003", "Water Leak", "Water", "River Dr", "Pending", "2025-10-22"}
        };
        JTable table = new JTable(data, columns);
        table.setRowHeight(28);
        table.getTableHeader().setBackground(teal);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // ===== MAP PLACEHOLDER =====
        JPanel mapPanel = new JPanel();
        mapPanel.setPreferredSize(new Dimension(200, 200));
        mapPanel.setBackground(new Color(240, 240, 240));
        mapPanel.setBorder(BorderFactory.createTitledBorder("Map View (Coming Soon)"));
        add(mapPanel, BorderLayout.SOUTH);

        // ===== WINDOW LISTENER =====
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                if (dashboard != null) dashboard.setVisible(true);
            }
        });

        setVisible(true);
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
