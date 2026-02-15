package com.college.complaint;

import javax.swing.*;
import java.awt.*;
import java.util.Vector;

public class AdminFrame extends JFrame {

    JTable table;

    public AdminFrame() {

        Color PRIMARY_PINK = new Color(255,182,193);
        Color DARK_PINK = new Color(219,112,147);

        setTitle("Admin Dashboard");
        setSize(800, 420);
        setLocationRelativeTo(null);

        Vector<String> cols = new Vector<>();
        cols.add("ID");
        cols.add("Name");
        cols.add("Category");
        cols.add("Description");
        cols.add("Status");

        table = new JTable(ComplaintService.getAllComplaints(), cols);

        JButton updateBtn = new JButton("Update Status");
        JButton refreshBtn = new JButton("Refresh");

        updateBtn.setBackground(DARK_PINK);
        refreshBtn.setBackground(DARK_PINK);
        updateBtn.setForeground(Color.WHITE);
        refreshBtn.setForeground(Color.WHITE);

        updateBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) return;

            int id = Integer.parseInt(table.getValueAt(row,0).toString());
            String status = JOptionPane.showInputDialog("Enter new status");
            ComplaintService.updateStatus(id,status);
            refresh();
        });

        refreshBtn.addActionListener(e -> refresh());

        JPanel bottom = new JPanel();
        bottom.setBackground(PRIMARY_PINK);
        bottom.add(updateBtn);
        bottom.add(refreshBtn);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        setVisible(true);
    }

    void refresh() {
        dispose();
        new AdminFrame();
    }
}
