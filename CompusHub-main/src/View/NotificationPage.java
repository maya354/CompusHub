package View;

import Model.FileManager;
import Model.Notification;
import Model.User;

import javax.swing.*;
import java.awt.*;

public class NotificationPage extends JFrame {

    private User currentUser;
    private FileManager fileManager;
    private JTextArea notificationArea;

    public NotificationPage(User currentUser, FileManager fileManager) {
        this.currentUser = currentUser;
        this.fileManager = fileManager;

        setTitle("Notifications");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
        setVisible(true);
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(255, 240, 245));

        JLabel title = new JLabel("Notifications", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(new Color(200, 70, 130));
        title.setBorder(BorderFactory.createEmptyBorder(30, 0, 20, 0));

        JPanel card = new JPanel(new BorderLayout(12, 12));
        card.setBackground(new Color(255, 250, 252));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 182, 193), 2),
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));

        notificationArea = new JTextArea();
        notificationArea.setEditable(false);
        notificationArea.setFont(new Font("Arial", Font.PLAIN, 14));
        notificationArea.setBackground(new Color(255, 245, 250));
        notificationArea.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JButton markReadButton = new JButton("Mark All Read");
        JButton refreshButton = new JButton("Refresh");
        JButton backButton = new JButton("Back");

        styleButton(markReadButton, new Color(255, 105, 180));
        styleButton(refreshButton, new Color(255, 160, 200));
        styleButton(backButton, new Color(200, 120, 180));

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        bottomPanel.setBackground(new Color(255, 250, 252));
        bottomPanel.add(markReadButton);
        bottomPanel.add(refreshButton);
        bottomPanel.add(backButton);

        card.add(new JScrollPane(notificationArea), BorderLayout.CENTER);
        card.add(bottomPanel, BorderLayout.SOUTH);

        JPanel centerWrapper = new JPanel(new BorderLayout());
        centerWrapper.setBackground(new Color(255, 240, 245));
        centerWrapper.setBorder(BorderFactory.createEmptyBorder(10, 60, 40, 60));
        centerWrapper.add(card, BorderLayout.CENTER);

        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(centerWrapper, BorderLayout.CENTER);

        add(mainPanel);

        loadNotifications();

        markReadButton.addActionListener(e -> markAllRead());
        refreshButton.addActionListener(e -> loadNotifications());

        backButton.addActionListener(e -> {
            new Dashboard(currentUser, fileManager);
            dispose();
        });
    }

    private void loadNotifications() {
        notificationArea.setText("");

        boolean found = false;

        for (Notification notification : fileManager.getNotifications()) {
            if (notification.getRecipient().equals(currentUser)) {
                notificationArea.append(
                        "🔔 Notification ID: " + notification.getId() + "\n" +
                                "Type: " + notification.getType() + "\n" +
                                "Message: " + notification.getMessage() + "\n" +
                                "Read: " + notification.isRead() + "\n" +
                                "Date: " + notification.getCreatedAt() + "\n" +
                                "-----------------------------\n\n"
                );
                found = true;
            }
        }

        if (!found) {
            notificationArea.setText("No notifications.");
        }
    }

    private void markAllRead() {
        for (Notification notification : fileManager.getNotifications()) {
            if (notification.getRecipient().equals(currentUser)) {
                notification.markAsRead();
            }
        }

        fileManager.saveAllNotifications(fileManager.getNotifications());
        PinkMessage.showSuccess(this, "All notifications marked as read.");
        loadNotifications();
    }

    private void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    }
}