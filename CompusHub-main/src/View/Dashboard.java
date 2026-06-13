package View;

import Model.FileManager;
import Model.User;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    private User currentUser;
    private FileManager fileManager;

    public Dashboard(User currentUser, FileManager fileManager) {
        this.currentUser = currentUser;
        this.fileManager = fileManager;

        setTitle("Student Platform - Dashboard");
        setSize(1000, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
        setVisible(true);
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(255, 245, 250));

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setPreferredSize(new Dimension(1000, 80));
        topBar.setBackground(new Color(245, 72, 140));
        topBar.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));

        JLabel logo = new JLabel("🎓  Student Platform");
        logo.setFont(new Font("Arial", Font.BOLD, 28));
        logo.setForeground(Color.WHITE);

        JButton logoutButton = new JButton("Logout");
        styleButton(logoutButton);

        topBar.add(logo, BorderLayout.WEST);
        topBar.add(logoutButton, BorderLayout.EAST);

        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(new Color(255, 245, 250));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(35, 70, 35, 70));

        JLabel welcome = new JLabel("♥  Welcome, " + currentUser.getFirstName() + "  ♥", SwingConstants.CENTER);
        welcome.setFont(new Font("Arial", Font.BOLD, 34));
        welcome.setForeground(new Color(145, 20, 85));
        welcome.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));

        JPanel cardsPanel = new JPanel(new GridLayout(3, 3, 25, 25));
        cardsPanel.setBackground(new Color(255, 245, 250));

        cardsPanel.add(createCard("👤", "Profile", () -> new ProfilePage(currentUser, fileManager)));
        cardsPanel.add(createCard("🔒", "Change Password", () -> new ChangePasswordPage(currentUser, fileManager)));
        cardsPanel.add(createCard("🔍", "Search", () -> new SearchPage(currentUser, fileManager)));
        cardsPanel.add(createCard("✏️", "Create Post", () -> new CreatePostPage(currentUser, fileManager)));
        cardsPanel.add(createCard("📰", "Feed", () -> new FeedPage(currentUser, fileManager)));
        cardsPanel.add(createCard("💬", "Chat", () -> new ChatPage(currentUser, fileManager)));
        cardsPanel.add(createCard("👥", "Friends", () -> new FriendRequestPage(currentUser, fileManager)));
        cardsPanel.add(createCard("🔔", "Notifications", () -> new NotificationPage(currentUser, fileManager)));

        contentPanel.add(welcome, BorderLayout.NORTH);
        contentPanel.add(cardsPanel, BorderLayout.CENTER);

        mainPanel.add(topBar, BorderLayout.NORTH);
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        add(mainPanel);

        logoutButton.addActionListener(e -> {
            new LoginPage(fileManager);
            dispose();
        });
    }

    private JPanel createCard(String icon, String title, Runnable action) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(new Color(255, 252, 254));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 190, 210), 2),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel iconLabel = new JLabel(icon, SwingConstants.CENTER);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 42));
        iconLabel.setForeground(new Color(230, 30, 110));

        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(new Color(145, 20, 85));

        JButton openButton = new JButton("Open  ›");
        styleButton(openButton);

        JPanel centerPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        centerPanel.setBackground(new Color(255, 252, 254));
        centerPanel.add(iconLabel);
        centerPanel.add(titleLabel);

        card.add(centerPanel, BorderLayout.CENTER);
        card.add(openButton, BorderLayout.SOUTH);

        openButton.addActionListener(e -> {
            action.run();
            dispose();
        });

        return card;
    }

    private void styleButton(JButton button) {
        button.setBackground(new Color(245, 72, 140));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    }
}