package View;

import Controller.UpdateUser;
import Model.FileManager;
import Model.User;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class ProfilePage extends JFrame {

    private User currentUser;
    private FileManager fileManager;

    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField emailField;
    private JLabel photoLabel;
    private String selectedPhotoPath;

    public ProfilePage(User currentUser, FileManager fileManager) {
        this.currentUser = currentUser;
        this.fileManager = fileManager;
        this.selectedPhotoPath = currentUser.getProfilePhotoPath();

        setTitle("Edit Profile");
        setSize(750, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
        setVisible(true);
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(255, 240, 245));

        JLabel title = new JLabel("Edit Your Profile", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(new Color(200, 70, 130));
        title.setBorder(BorderFactory.createEmptyBorder(25, 0, 20, 0));

        JPanel card = new JPanel(new BorderLayout(15, 15));
        card.setBackground(new Color(255, 250, 252));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 182, 193), 2),
                BorderFactory.createEmptyBorder(25, 45, 25, 45)
        ));

        photoLabel = new JLabel("", SwingConstants.CENTER);
        photoLabel.setPreferredSize(new Dimension(150, 150));
        photoLabel.setBorder(BorderFactory.createLineBorder(new Color(255, 182, 193), 2));
        loadPhoto();

        JButton choosePhotoButton = new JButton("Choose Photo");
        styleButton(choosePhotoButton, new Color(255, 105, 180));

        JPanel photoPanel = new JPanel(new BorderLayout(10, 10));
        photoPanel.setBackground(new Color(255, 250, 252));
        photoPanel.add(photoLabel, BorderLayout.CENTER);
        photoPanel.add(choosePhotoButton, BorderLayout.SOUTH);

        JPanel fieldsPanel = new JPanel(new GridLayout(4, 1, 12, 12));
        fieldsPanel.setBackground(new Color(255, 250, 252));

        firstNameField = new JTextField(currentUser.getFirstName());
        firstNameField.setBorder(BorderFactory.createTitledBorder("First Name"));

        lastNameField = new JTextField(currentUser.getLastName());
        lastNameField.setBorder(BorderFactory.createTitledBorder("Last Name"));

        emailField = new JTextField(currentUser.getEmail());
        emailField.setBorder(BorderFactory.createTitledBorder("Email"));

        JButton saveButton = new JButton("Save Changes");
        JButton backButton = new JButton("Back");

        styleButton(saveButton, new Color(255, 105, 180));
        styleButton(backButton, new Color(200, 120, 180));

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 15, 10));
        buttonPanel.setBackground(new Color(255, 250, 252));
        buttonPanel.add(saveButton);
        buttonPanel.add(backButton);

        fieldsPanel.add(firstNameField);
        fieldsPanel.add(lastNameField);
        fieldsPanel.add(emailField);
        fieldsPanel.add(buttonPanel);

        card.add(photoPanel, BorderLayout.WEST);
        card.add(fieldsPanel, BorderLayout.CENTER);

        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setBackground(new Color(255, 240, 245));
        centerWrapper.add(card);

        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(centerWrapper, BorderLayout.CENTER);

        add(mainPanel);

        choosePhotoButton.addActionListener(e -> choosePhoto());
        saveButton.addActionListener(e -> saveChanges());

        backButton.addActionListener(e -> {
            new Dashboard(currentUser, fileManager);
            dispose();
        });
    }

    private void choosePhoto() {
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            selectedPhotoPath = file.getAbsolutePath();
            loadPhoto();
        }
    }

    private void loadPhoto() {
        if (selectedPhotoPath != null && !selectedPhotoPath.isEmpty()) {
            ImageIcon icon = new ImageIcon(selectedPhotoPath);
            Image image = icon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
            photoLabel.setIcon(new ImageIcon(image));
            photoLabel.setText("");
        } else {
            photoLabel.setIcon(null);
            photoLabel.setText("No Photo");
            photoLabel.setFont(new Font("Arial", Font.BOLD, 14));
            photoLabel.setForeground(new Color(200, 70, 130));
        }
    }

    private void saveChanges() {
        currentUser.setFirstName(firstNameField.getText());
        currentUser.setLastName(lastNameField.getText());
        currentUser.setEmail(emailField.getText());
        currentUser.setProfilePhotoPath(selectedPhotoPath);

        UpdateUser updater = new UpdateUser(currentUser, fileManager);
        boolean success = updater.update();

        if (success) {
            PinkMessage.showSuccess(this, "Profile updated!");
            new Dashboard(currentUser, fileManager);
            dispose();
        } else {
            PinkMessage.showError(this, "Update failed.");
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