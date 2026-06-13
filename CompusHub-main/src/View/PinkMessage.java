package View;

import javax.swing.*;
import java.awt.*;

public class PinkMessage {

    public static void showSuccess(Component parent, String text) {
        show(parent, text, new Color(255, 240, 245), new Color(200, 30, 120));
    }

    public static void showError(Component parent, String text) {
        show(parent, text, new Color(255, 235, 240), new Color(180, 20, 80));
    }

    public static void showInfo(Component parent, String text) {
        show(parent, text, new Color(255, 240, 245), new Color(200, 70, 130));
    }

    private static void show(Component parent, String text, Color background, Color textColor) {
        JDialog dialog = new JDialog((Frame) null, "Message", true);
        dialog.setSize(360, 170);
        dialog.setLocationRelativeTo(parent);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(background);
        panel.setBorder(BorderFactory.createEmptyBorder(25, 30, 20, 30));

        JLabel messageLabel = new JLabel(text, SwingConstants.CENTER);
        messageLabel.setFont(new Font("Arial", Font.BOLD, 18));
        messageLabel.setForeground(textColor);

        JButton okButton = new JButton("OK");
        okButton.setBackground(new Color(255, 105, 180));
        okButton.setForeground(Color.WHITE);
        okButton.setFont(new Font("Arial", Font.BOLD, 14));
        okButton.setFocusPainted(false);
        okButton.setBorder(BorderFactory.createEmptyBorder(8, 30, 8, 30));

        okButton.addActionListener(e -> dialog.dispose());

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(background);
        buttonPanel.add(okButton);

        panel.add(messageLabel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        dialog.add(panel);
        dialog.setVisible(true);
    }
}
