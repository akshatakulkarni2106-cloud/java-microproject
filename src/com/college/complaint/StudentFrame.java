package com.college.complaint;

import javax.swing.*;
import java.awt.*;

public class StudentFrame extends JFrame {

    public StudentFrame() {

        Color PRIMARY_PINK = new Color(255,182,193);
        Color SOFT_PINK = new Color(255,228,235);
        Color DARK_PINK = new Color(219,112,147);

        setTitle("Student Complaint Form");
        setSize(450, 500);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(PRIMARY_PINK);

        JLabel title = new JLabel("Submit Your Complaint 🌸", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBorder(BorderFactory.createEmptyBorder(15,10,15,10));

        JPanel form = new JPanel(new GridLayout(8,1,8,8));
        form.setBackground(SOFT_PINK);
        form.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JTextField nameField = new JTextField();
        JComboBox<String> categoryBox =
                new JComboBox<>(new String[]{"WiFi", "Water", "Classroom", "Other"});
        JTextArea descArea = new JTextArea(3,20);

        JButton submitBtn = new JButton("Submit Complaint");
        JButton statusBtn = new JButton("Check Status");

        submitBtn.setBackground(DARK_PINK);
        statusBtn.setBackground(DARK_PINK);
        submitBtn.setForeground(Color.WHITE);
        statusBtn.setForeground(Color.WHITE);

        submitBtn.addActionListener(e -> {
            Complaint c = new Complaint(
                    nameField.getText(),
                    categoryBox.getSelectedItem().toString(),
                    descArea.getText()
            );
            ComplaintService.addComplaint(c);
            JOptionPane.showMessageDialog(this,"Complaint Submitted 💗");
        });

        statusBtn.addActionListener(e -> {
            String name = JOptionPane.showInputDialog("Enter your name");
            JOptionPane.showMessageDialog(this,
                    ComplaintService.getStatusByName(name));
        });

        form.add(new JLabel("Student Name"));
        form.add(nameField);
        form.add(new JLabel("Category"));
        form.add(categoryBox);
        form.add(new JLabel("Description"));
        form.add(new JScrollPane(descArea));
        form.add(submitBtn);
        form.add(statusBtn);

        main.add(title, BorderLayout.NORTH);
        main.add(form, BorderLayout.CENTER);

        add(main);
        setVisible(true);
    }
}
