package View;

import Model.FileManager;
import Model.FriendRequest;
import Model.Notification;
import Model.User;

import javax.swing.*;
import java.awt.*;

public class FriendRequestPage extends JFrame {

    private User currentUser;
    private FileManager fileManager;
    private JTextField receiverEmailField;
    private JTextArea requestArea;

    public FriendRequestPage(User currentUser, FileManager fileManager) {
        this.currentUser = currentUser;
        this.fileManager = fileManager;

        setTitle("Friends");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
        setVisible(true);
    }

    private void initUI() {

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(255, 240, 245));

        JLabel title = new JLabel("Friends & Requests", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(new Color(200, 70, 130));
        title.setBorder(BorderFactory.createEmptyBorder(25, 0, 20, 0));

        JPanel card = new JPanel(new BorderLayout(12, 12));
        card.setBackground(new Color(255, 250, 252));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 182, 193), 2),
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        topPanel.setBackground(new Color(255, 250, 252));

        receiverEmailField = new JTextField(18);
        receiverEmailField.setBorder(BorderFactory.createTitledBorder("Friend Email"));

        JButton sendButton = new JButton("Send Request");
        JButton acceptButton = new JButton("Accept");
        JButton declineButton = new JButton("Decline");
        JButton refreshButton = new JButton("Refresh");
        JButton backButton = new JButton("Back");

        styleButton(sendButton, new Color(255, 105, 180));
        styleButton(acceptButton, new Color(255, 160, 200));
        styleButton(declineButton, new Color(255, 80, 120));
        styleButton(refreshButton, new Color(200, 120, 180));
        styleButton(backButton, new Color(180, 100, 160));

        topPanel.add(receiverEmailField);
        topPanel.add(sendButton);
        topPanel.add(acceptButton);
        topPanel.add(declineButton);
        topPanel.add(refreshButton);
        topPanel.add(backButton);

        requestArea = new JTextArea();
        requestArea.setEditable(false);
        requestArea.setFont(new Font("Arial", Font.PLAIN, 14));
        requestArea.setBackground(new Color(255, 245, 250));
        requestArea.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JScrollPane scrollPane = new JScrollPane(requestArea);

        card.add(topPanel, BorderLayout.NORTH);
        card.add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        bottomPanel.setBackground(new Color(255, 240, 245));
        bottomPanel.add(backButton);
        card.add(bottomPanel, BorderLayout.SOUTH);

        JPanel centerWrapper = new JPanel(new BorderLayout());
        centerWrapper.setBackground(new Color(255, 240, 245));
        centerWrapper.setBorder(BorderFactory.createEmptyBorder(10, 60, 40, 60));
        centerWrapper.add(card, BorderLayout.CENTER);

        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(centerWrapper, BorderLayout.CENTER);

        add(mainPanel);

        loadRequests();

        sendButton.addActionListener(e -> sendRequest());
        acceptButton.addActionListener(e -> acceptRequest());
        declineButton.addActionListener(e -> declineRequest());
        refreshButton.addActionListener(e -> loadRequests());

        backButton.addActionListener(e -> {
            new Dashboard(currentUser, fileManager);
            dispose();
        });
    }

    private void sendRequest() {
        String email = receiverEmailField.getText().trim();

        if (email.isEmpty()) {
            PinkMessage.showError(this, "Enter an email.");
            return;
        }

        User receiver = fileManager.findUserByEmail(email);

        if (receiver == null) {
            PinkMessage.showError(this, "User not found.");
            return;
        }

        if (receiver.equals(currentUser)) {
            PinkMessage.showError(this, "You cannot add yourself.");
            return;
        }

        if (currentUser.getFriends().contains(receiver)) {
            PinkMessage.showError(this, "Already friends.");
            return;
        }

        FriendRequest request = new FriendRequest(currentUser, receiver);
        fileManager.addFriendRequest(request);

        fileManager.addNotification(new Notification(
                receiver,
                currentUser.getFirstName() + " sent you a friend request.",
                Notification.Type.FRIEND_REQUEST
        ));

        PinkMessage.showSuccess(this, "Request sent!");
        loadRequests();
    }

    private void acceptRequest() {
        String idInput = JOptionPane.showInputDialog(this, "Enter request ID:");

        if (idInput == null || idInput.isEmpty()) return;

        int id = Integer.parseInt(idInput);

        for (FriendRequest request : fileManager.getFriendRequests()) {
            if (request.getId() == id &&
                    request.getReceiver().equals(currentUser) &&
                    request.getStatus() == FriendRequest.Status.PENDING) {

                request.accept(request.getSender().getFriends(), currentUser.getFriends());

                fileManager.saveAllFriendRequests(fileManager.getFriendRequests());
                fileManager.saveAllUsers(fileManager.readUsers());

                PinkMessage.showSuccess(this, "Accepted!");
                loadRequests();
                return;
            }
        }

        PinkMessage.showError(this, "Request not found.");
    }

    private void declineRequest() {
        String idInput = JOptionPane.showInputDialog(this, "Enter request ID:");

        if (idInput == null || idInput.isEmpty()) return;

        int id = Integer.parseInt(idInput);

        for (FriendRequest request : fileManager.getFriendRequests()) {
            if (request.getId() == id &&
                    request.getReceiver().equals(currentUser) &&
                    request.getStatus() == FriendRequest.Status.PENDING) {

                request.decline();
                fileManager.saveAllFriendRequests(fileManager.getFriendRequests());

                PinkMessage.showInfo(this, "Declined.");
                loadRequests();
                return;
            }
        }

        PinkMessage.showError(this, "Request not found.");
    }

    private void loadRequests() {
        requestArea.setText("");

        requestArea.append("💖 My Friends:\n\n");

        if (currentUser.getFriends().isEmpty()) {
            requestArea.append("No friends yet.\n");
        } else {
            for (User friend : currentUser.getFriends()) {
                requestArea.append("👤 " + friend.getFirstName() + " " + friend.getLastName() +
                        "\n📧 " + friend.getEmail() + "\n\n");
            }
        }

        requestArea.append("\n📩 Pending Requests:\n\n");

        boolean found = false;

        for (FriendRequest request : fileManager.getFriendRequests()) {
            if (request.getReceiver().equals(currentUser)
                    && request.getStatus() == FriendRequest.Status.PENDING) {

                requestArea.append(
                        "ID: " + request.getId() + "\n" +
                                "From: " + request.getSender().getFirstName() + " " +
                                request.getSender().getLastName() + "\n\n"
                );
                found = true;
            }
        }

        if (!found) {
            requestArea.append("No pending requests.\n");
        }
    }

    private void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
    }
}