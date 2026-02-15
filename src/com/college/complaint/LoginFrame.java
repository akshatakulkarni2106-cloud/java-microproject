package com.college.complaint;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {

    private boolean darkMode = false;
    private JPanel card;
    private JLabel title, subtitle;

    public LoginFrame() {

        setTitle("College Complaint Management System");
        setSize(480, 360);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false); // Windows title bar stays visible

        GradientPanel mainPanel = new GradientPanel();
        mainPanel.setLayout(new GridBagLayout());

        // Card panel
        card = new JPanel(new GridLayout(5, 1, 15, 15));
        card.setPreferredSize(new Dimension(330, 240));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Title
        title = new JLabel("Welcome", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(new Color(219, 112, 147));

        // Subtitle
        subtitle = new JLabel("Choose Login Type", SwingConstants.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);

        // Buttons
        JButton studentBtn = new FancyButton("Student Login");
        JButton adminBtn = new FancyButton("Admin Login");

        // Dark mode toggle
        JToggleButton toggle = new JToggleButton("Dark Mode");
        toggle.setFocusPainted(false);
        toggle.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        toggle.addActionListener(e -> toggleTheme(toggle));

        studentBtn.addActionListener(e -> {
            new StudentFrame();
            dispose();
        });

        adminBtn.addActionListener(e -> {
            new AdminFrame();
            dispose();
        });

        card.add(title);
        card.add(subtitle);
        card.add(studentBtn);
        card.add(adminBtn);
        card.add(toggle);

        mainPanel.add(card);
        add(mainPanel);

        setVisible(true);
    }

    // 🌙 Light / Dark Mode
    private void toggleTheme(JToggleButton toggle) {
        darkMode = !darkMode;

        if (darkMode) {
            card.setBackground(new Color(45, 45, 45));
            title.setForeground(Color.PINK);
            subtitle.setForeground(Color.LIGHT_GRAY);
            toggle.setText("Light Mode");
        } else {
            card.setBackground(Color.WHITE);
            title.setForeground(new Color(219, 112, 147));
            subtitle.setForeground(Color.GRAY);
            toggle.setText("Dark Mode");
        }
        repaint();
    }

    // Gradient Background
    class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            GradientPaint gp = new GradientPaint(
                    0, 0, new Color(255, 182, 193),
                    0, getHeight(), new Color(255, 228, 235)
            );
            g2.setPaint(gp);
            g2.fillRect(0, 0, getWidth(), getHeight());
        }
    }

    // Rounded Button with Hover Effect
    class FancyButton extends JButton {

        private final Color normal = new Color(219, 112, 147);
        private final Color hover = new Color(199, 21, 133);

        FancyButton(String text) {
            super(text);
            setFont(new Font("Segoe UI", Font.BOLD, 14));
            setForeground(Color.WHITE);
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setBackground(normal);

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    setBackground(hover);
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    setBackground(normal);
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
            super.paintComponent(g);
        }
    }
}
