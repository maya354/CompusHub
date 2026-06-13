package View;

import Model.FileManager;
import Model.User;
import search.SearchBySkill;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class SearchPage extends JFrame {

    private User currentUser;
    private FileManager fileManager;
    private JTextField skillField;
    private JTextArea resultArea;

    public SearchPage(User currentUser, FileManager fileManager) {
        this.currentUser = currentUser;
        this.fileManager = fileManager;

        setTitle("Search by Skill");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
        setVisible(true);
    }

    private void initUI() {

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(255, 240, 245));

        JLabel title = new JLabel("Search by Skill", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(new Color(200, 70, 130));
        title.setBorder(BorderFactory.createEmptyBorder(30, 0, 20, 0));

        JPanel card = new JPanel(new BorderLayout(10, 10));
        card.setBackground(new Color(255, 250, 252));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 182, 193), 2),
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        topPanel.setBackground(new Color(255, 250, 252));

        skillField = new JTextField(15);
        skillField.setBorder(BorderFactory.createTitledBorder("Enter Skill"));

        JButton searchButton = new JButton("Search");
        JButton backButton = new JButton("Back");

        styleButton(searchButton, new Color(255, 105, 180));
        styleButton(backButton, new Color(200, 120, 180));

        topPanel.add(skillField);
        topPanel.add(searchButton);
        topPanel.add(backButton);

        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Arial", Font.PLAIN, 14));
        resultArea.setBackground(new Color(255, 245, 250));
        resultArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(resultArea);

        card.add(topPanel, BorderLayout.NORTH);
        card.add(scrollPane, BorderLayout.CENTER);

        JPanel centerWrapper = new JPanel(new BorderLayout());
        centerWrapper.setBackground(new Color(255, 240, 245));
        centerWrapper.setBorder(BorderFactory.createEmptyBorder(10, 60, 40, 60));
        centerWrapper.add(card, BorderLayout.CENTER);

        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(centerWrapper, BorderLayout.CENTER);

        add(mainPanel);

        searchButton.addActionListener(e -> search());

        backButton.addActionListener(e -> {
            new Dashboard(currentUser, fileManager);
            dispose();
        });
    }

    private void search() {
        String skill = skillField.getText().trim();

        if (skill.isEmpty()) {
            PinkMessage.showError(this, "Enter a skill first!");
            return;
        }

        SearchBySkill search = new SearchBySkill(fileManager);
        ArrayList<User> users = search.search(skill);

        resultArea.setText("");

        if (users.isEmpty()) {
            resultArea.setText("No users found.");
        } else {
            for (User u : users) {
                resultArea.append(
                        "👤 " + u.getFirstName() + " " + u.getLastName() +
                                "\n📧 " + u.getEmail() +
                                "\n💡 Skill: " + u.getSkill() +
                                "\n-------------------------\n"
                );
            }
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