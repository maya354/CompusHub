package View;

import Controller.ChangePassword;
import Model.FileManager;
import Model.User;

import javax.swing.*;
import java.awt.*;

public class ChangePasswordPage extends JFrame {

    private User currentUser;
    private FileManager fileManager;
    private JPasswordField newPasswordField;

    public ChangePasswordPage(User currentUser, FileManager fileManager) {
        this.currentUser = currentUser;
        this.fileManager = fileManager;

        setTitle("Change Password");
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
        setVisible(true);
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(255, 240, 245));

        JLabel title = new JLabel("Change Password", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(new Color(200, 70, 130));
        title.setBorder(BorderFactory.createEmptyBorder(35, 0, 20, 0));

        JPanel card = new JPanel(new GridLayout(3, 1, 12, 12));
        card.setBackground(new Color(255, 250, 252));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 182, 193), 2),
                BorderFactory.createEmptyBorder(35, 55, 35, 55)
        ));

        newPasswordField = new JPasswordField();
        newPasswordField.setBorder(BorderFactory.createTitledBorder("New Password"));

        JButton saveButton = new JButton("Save Password");
        JButton backButton = new JButton("Back");

        styleButton(saveButton, new Color(255, 105, 180));
        styleButton(backButton, new Color(200, 120, 180));

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 15, 10));
        buttonPanel.setBackground(new Color(255, 250, 252));
        buttonPanel.add(saveButton);
        buttonPanel.add(backButton);

        card.add(newPasswordField);
        card.add(buttonPanel);

        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setBackground(new Color(255, 240, 245));
        centerWrapper.add(card);

        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(centerWrapper, BorderLayout.CENTER);

        add(mainPanel);

        saveButton.addActionListener(e -> changePassword());

        backButton.addActionListener(e -> {
            new Dashboard(currentUser, fileManager);
            dispose();
        });
    }

    private void changePassword() {
        String newPassword = new String(newPasswordField.getPassword());

        if (newPassword.isEmpty()) {
            PinkMessage.showError(this, "Password cannot be empty.");
            return;
        }

        ChangePassword cp = new ChangePassword(currentUser.getID(), newPassword, fileManager);
        boolean changed = cp.change();

        if (changed) {
            currentUser.setPassword(newPassword);
            PinkMessage.showSuccess(this, "Password changed successfully!");
            new Dashboard(currentUser, fileManager);
            dispose();
        } else {
            PinkMessage.showError(this, "Could not change password.");
        }
    }

    private void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    }
}
