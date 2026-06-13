package View;

import Model.FileManager;
import Model.User;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class ForgotPasswordPage extends JFrame {

    private FileManager fileManager;
    private JTextField emailField;
    private JTextField codeField;
    private JPasswordField newPasswordField;

    private User foundUser;
    private String generatedCode;

    public ForgotPasswordPage(FileManager fileManager) {
        this.fileManager = fileManager;

        setTitle("Forgot Password");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
        setVisible(true);
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(255, 240, 245));

        JLabel title = new JLabel("Forgot Password", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(new Color(200, 70, 130));
        title.setBorder(BorderFactory.createEmptyBorder(30, 0, 20, 0));

        JPanel card = new JPanel(new GridLayout(6, 1, 12, 12));
        card.setBackground(new Color(255, 250, 252));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 182, 193), 2),
                BorderFactory.createEmptyBorder(35, 55, 35, 55)
        ));

        emailField = new JTextField();
        emailField.setBorder(BorderFactory.createTitledBorder("Your Email"));

        codeField = new JTextField();
        codeField.setBorder(BorderFactory.createTitledBorder("Verification Code"));

        newPasswordField = new JPasswordField();
        newPasswordField.setBorder(BorderFactory.createTitledBorder("New Password"));

        JButton sendCodeButton = new JButton("Send Code");
        JButton resetButton = new JButton("Reset Password");
        JButton backButton = new JButton("Back");

        styleButton(sendCodeButton, new Color(255, 105, 180));
        styleButton(resetButton, new Color(255, 160, 200));
        styleButton(backButton, new Color(200, 120, 180));

        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        buttonPanel.setBackground(new Color(255, 250, 252));
        buttonPanel.add(sendCodeButton);
        buttonPanel.add(resetButton);
        buttonPanel.add(backButton);

        card.add(emailField);
        card.add(codeField);
        card.add(newPasswordField);
        card.add(buttonPanel);

        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setBackground(new Color(255, 240, 245));
        centerWrapper.add(card);

        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(centerWrapper, BorderLayout.CENTER);

        add(mainPanel);

        sendCodeButton.addActionListener(e -> sendCode());
        resetButton.addActionListener(e -> resetPassword());

        backButton.addActionListener(e -> {
            new LoginPage(fileManager);
            dispose();
        });
    }

    private void sendCode() {
        String email = emailField.getText().trim();

        if (email.isEmpty()) {
            PinkMessage.showError(this, "Enter your email.");
            return;
        }

        foundUser = fileManager.findUserByEmail(email);

        if (foundUser == null) {
            PinkMessage.showError(this, "No account found with this email.");
            return;
        }

        generatedCode = generateCode();

        // For demo: this simulates sending code to email
        PinkMessage.showInfo(this,
                "Verification code sent to: " + email + "\nYour demo code is: " + generatedCode
        );
    }

    private void resetPassword() {
        if (foundUser == null || generatedCode == null) {
            PinkMessage.showError(this, "Send code first.");
            return;
        }

        String enteredCode = codeField.getText().trim();
        String newPassword = new String(newPasswordField.getPassword());

        if (enteredCode.isEmpty() || newPassword.isEmpty()) {
            PinkMessage.showError(this, "Fill all fields.");
            return;
        }

        if (!enteredCode.equals(generatedCode)) {
            PinkMessage.showError(this, "Wrong verification code.");
            return;
        }

        foundUser.setPassword(newPassword);
        fileManager.saveAllUsers(fileManager.readUsers());

        PinkMessage.showSuccess(this, "Password reset successfully!");

        new LoginPage(fileManager);
        dispose();
    }

    private String generateCode() {
        Random random = new Random();
        int code = 100000 + random.nextInt(900000);
        return String.valueOf(code);
    }

    private void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
    }
}