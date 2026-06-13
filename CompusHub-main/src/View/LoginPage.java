package View;

import Controller.ReadUser;
import Model.FileManager;
import Model.User;

import javax.swing.*;
import java.awt.*;

public class LoginPage extends JFrame {

    private JTextField emailField;
    private JPasswordField passwordField;
    private FileManager fileManager;

    public LoginPage(FileManager fileManager) {
        this.fileManager = fileManager;

        setTitle("Student Platform - Login");
        setSize(750, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
        setVisible(true);
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(255, 240, 245));

        JLabel title = new JLabel("Student Platform", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setForeground(new Color(200, 70, 130));
        title.setBorder(BorderFactory.createEmptyBorder(30, 0, 20, 0));

        JPanel card = new JPanel();
        card.setLayout(new GridLayout(5, 1, 12, 12));
        card.setBackground(new Color(255, 250, 252));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 182, 193), 2),
                BorderFactory.createEmptyBorder(35, 55, 35, 55)
        ));

        JLabel loginTitle = new JLabel("Login to your account", SwingConstants.CENTER);
        loginTitle.setFont(new Font("Arial", Font.BOLD, 22));
        loginTitle.setForeground(new Color(180, 60, 120));

        emailField = new JTextField();
        emailField.setBorder(BorderFactory.createTitledBorder("Email"));

        passwordField = new JPasswordField();
        passwordField.setBorder(BorderFactory.createTitledBorder("Password"));

        JButton loginButton = new JButton("Login");
        JButton registerButton = new JButton("Create Account");
        JButton forgotButton = new JButton("Forgot Password?");

        styleButton(loginButton, new Color(255, 105, 180));
        styleButton(registerButton, new Color(255, 160, 200));
        styleButton(forgotButton, new Color(200, 120, 180));

        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 12, 10));
        buttonPanel.setBackground(new Color(255, 250, 252));
        buttonPanel.add(loginButton);
        buttonPanel.add(registerButton);
        buttonPanel.add(forgotButton);

        card.add(loginTitle);
        card.add(emailField);
        card.add(passwordField);
        card.add(buttonPanel);

        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setBackground(new Color(255, 240, 245));
        centerWrapper.add(card);

        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(centerWrapper, BorderLayout.CENTER);

        add(mainPanel);

        loginButton.addActionListener(e -> login());

        registerButton.addActionListener(e -> {
            new RegisterPage(fileManager);
            dispose();
        });

        forgotButton.addActionListener(e -> {
            new ForgotPasswordPage(fileManager);
            dispose();
        });
    }

    private void login() {
        String email = emailField.getText();
        String password = new String(passwordField.getPassword());

        ReadUser reader = new ReadUser(email, password, fileManager);

        if (reader.isLoggedIn()) {
            User user = reader.getUser();
            PinkMessage.showSuccess(this, "Login successful!");
            new Dashboard(user, fileManager);
            dispose();
        } else {
            PinkMessage.showError(this, "Invalid email or password");
        }
    }

    private void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
    }
}