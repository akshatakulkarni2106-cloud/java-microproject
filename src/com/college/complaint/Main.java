package com.college.complaint;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        // ⭐ Modern UI
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception ignored) {}

        new com.college.complaint.LoginFrame();
    }
}
