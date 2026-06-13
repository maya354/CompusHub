package View;

import Model.FileManager;
import Model.User;

import javax.swing.*;
import java.awt.*;

public class RegisterPage extends JFrame {

    private JTextField firstNameField, lastNameField, emailField, skillField;
    private JPasswordField passwordField;
    private FileManager fileManager;

    public RegisterPage(FileManager fileManager) {
        this.fileManager = fileManager;

        setTitle("Register");
        setSize(700, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
        setVisible(true);
    }

    private void initUI() {

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(255, 240, 245));

        JLabel title = new JLabel("Create Your Account", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(new Color(200, 70, 130));
        title.setBorder(BorderFactory.createEmptyBorder(30, 0, 20, 0));

        JPanel card = new JPanel(new GridLayout(7, 1, 12, 12));
        card.setBackground(new Color(255, 250, 252));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 182, 193), 2),
                BorderFactory.createEmptyBorder(30, 50, 30, 50)
        ));

        firstNameField = new JTextField();
        firstNameField.setBorder(BorderFactory.createTitledBorder("First Name"));

        lastNameField = new JTextField();
        lastNameField.setBorder(BorderFactory.createTitledBorder("Last Name"));

        emailField = new JTextField();
        emailField.setBorder(BorderFactory.createTitledBorder("Email"));

        passwordField = new JPasswordField();
        passwordField.setBorder(BorderFactory.createTitledBorder("Password"));

        skillField = new JTextField();
        skillField.setBorder(BorderFactory.createTitledBorder("Skill"));

        JButton registerButton = new JButton("Register");
        JButton backButton = new JButton("Back");

        styleButton(registerButton, new Color(255, 105, 180));
        styleButton(backButton, new Color(200, 120, 180));

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 15, 10));
        buttonPanel.setBackground(new Color(255, 250, 252));
        buttonPanel.add(registerButton);
        buttonPanel.add(backButton);

        card.add(firstNameField);
        card.add(lastNameField);
        card.add(emailField);
        card.add(passwordField);
        card.add(skillField);
        card.add(buttonPanel);

        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setBackground(new Color(255, 240, 245));
        centerWrapper.add(card);

        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(centerWrapper, BorderLayout.CENTER);

        add(mainPanel);

        registerButton.addActionListener(e -> register());

        backButton.addActionListener(e -> {
            new LoginPage(fileManager);
            dispose();
        });
    }

    private void register() {

        if (firstNameField.getText().isEmpty() ||
                lastNameField.getText().isEmpty() ||
                emailField.getText().isEmpty() ||
                passwordField.getPassword().length == 0) {

            PinkMessage.showError(this, "Fill all fields!");
            return;
        }

        User user = new User();
        user.setID();
        user.setFirstName(firstNameField.getText());
        user.setLastName(lastNameField.getText());
        user.setEmail(emailField.getText());
        user.setPassword(new String(passwordField.getPassword()));
        user.setSkill(skillField.getText());

        fileManager.saveUser(user);

        PinkMessage.showSuccess(this, "Account created!");

        new LoginPage(fileManager);
        dispose();
    }

    private void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    }
}