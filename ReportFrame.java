import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;

public class ReportFrame extends JFrame {

    private JTextField txtTitle, txtLocation;
    private JComboBox<String> cmbCategory, cmbSeverity;
    private JTextArea txtDescription;
    private JLabel lblPhotoPath;
    private File selectedPhoto;
    private MainDashboardFrame dashboard; // Reference to dashboard

    public ReportFrame(MainDashboardFrame dashboard) {
        this.dashboard = dashboard;

        setTitle("Urban Connect — Submit Report");
        setSize(800, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        Color teal = new Color(0, 140, 140);
        Color grayBg = new Color(245, 245, 245);
        Color white = Color.WHITE;

        // ===== HEADER =====
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(grayBg);
        header.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JButton btnBack = new JButton("← Back");
        styleButton(btnBack, teal, white);
        btnBack.setPreferredSize(new Dimension(100, 35));
        btnBack.addActionListener(e -> {
            // Show dashboard and close this report window
            if (dashboard != null) {
                dashboard.setVisible(true);
            }
            dispose();
        });

        JLabel lblTitle = new JLabel("SUBMIT A NEW REPORT", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial Black", Font.BOLD, 20));

        header.add(btnBack, BorderLayout.WEST);
        header.add(lblTitle, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);

        // ===== FORM PANEL =====
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(white);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        // Issue Title
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Issue Title *"), gbc);
        gbc.gridy++;
        txtTitle = new JTextField();
        formPanel.add(txtTitle, gbc);

        // Category & Severity
        gbc.gridy++;
        JPanel categoryPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        JPanel left = new JPanel(new BorderLayout());
        left.add(new JLabel("Category *"), BorderLayout.NORTH);
        cmbCategory = new JComboBox<>(new String[]{
                "Select a category", "Road", "Water", "Electricity", "Garbage", "Other"
        });
        left.add(cmbCategory, BorderLayout.CENTER);

        JPanel right = new JPanel(new BorderLayout());
        right.add(new JLabel("Severity of Issue"), BorderLayout.NORTH);
        cmbSeverity = new JComboBox<>(new String[]{
                "Select severity", "Low", "Medium", "High", "Critical"
        });
        right.add(cmbSeverity, BorderLayout.CENTER);

        categoryPanel.add(left);
        categoryPanel.add(right);
        formPanel.add(categoryPanel, gbc);

        // Location
        gbc.gridy++;
        formPanel.add(new JLabel("Location *"), gbc);
        gbc.gridy++;
        txtLocation = new JTextField();
        formPanel.add(txtLocation, gbc);

        // Description
        gbc.gridy++;
        formPanel.add(new JLabel("Detailed Description"), gbc);
        gbc.gridy++;
        txtDescription = new JTextArea(5, 20);
        txtDescription.setLineWrap(true);
        txtDescription.setWrapStyleWord(true);
        JScrollPane scroll = new JScrollPane(txtDescription);
        formPanel.add(scroll, gbc);

        // Photo Upload
        gbc.gridy++;
        formPanel.add(new JLabel("Photo (Optional)"), gbc);
        gbc.gridy++;
        JButton btnUpload = new JButton("Click to upload image (PNG, JPG up to 5MB)");
        styleButton(btnUpload, teal, white);
        btnUpload.addActionListener(e -> choosePhoto());
        formPanel.add(btnUpload, gbc);

        gbc.gridy++;
        lblPhotoPath = new JLabel("No file selected");
        lblPhotoPath.setForeground(Color.GRAY);
        formPanel.add(lblPhotoPath, gbc);

        add(formPanel, BorderLayout.CENTER);

        // ===== FOOTER =====
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        footer.setBackground(grayBg);

        JButton btnSubmit = new JButton("Submit Report");
        styleButton(btnSubmit, Color.BLACK, white);
        btnSubmit.addActionListener(e -> submitForm());

        JButton btnClear = new JButton("Clear");
        styleButton(btnClear, teal, white);
        btnClear.addActionListener(e -> clearForm());

        footer.add(btnSubmit);
        footer.add(btnClear);
        add(footer, BorderLayout.SOUTH);

        // If this window is closed with the X, ensure dashboard reappears
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                if (dashboard != null) {
                    dashboard.setVisible(true);
                }
            }
        });

        // show
        // Do not call setVisible(true) here if you want to control from MainDashboardFrame;
        // but safe to call so file can also be run standalone if needed.
        setVisible(true);
    }

    private void styleButton(JButton button, Color bg, Color fg) {
        button.setBackground(bg);
        button.setForeground(fg);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
    }

    private void choosePhoto() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select an Image");
        chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Image Files", "jpg", "jpeg", "png"));
        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            selectedPhoto = chooser.getSelectedFile();
            lblPhotoPath.setText(selectedPhoto.getName());
        }
    }

    private void submitForm() {
        if (txtTitle.getText().trim().isEmpty()
                || txtLocation.getText().trim().isEmpty()
                || cmbCategory.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "Please fill in all required fields (*)", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        JOptionPane.showMessageDialog(this, "Report submitted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        clearForm();
    }

    private void clearForm() {
        txtTitle.setText("");
        txtLocation.setText("");
        txtDescription.setText("");
        cmbCategory.setSelectedIndex(0);
        cmbSeverity.setSelectedIndex(0);
        lblPhotoPath.setText("No file selected");
        selectedPhoto = null;
    }
}
