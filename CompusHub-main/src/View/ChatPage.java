package View;

import Model.Conversation;
import Model.FileManager;
import Model.Message;
import Model.User;

import javax.swing.*;
import java.awt.*;

public class ChatPage extends JFrame {

    private User currentUser;
    private FileManager fileManager;

    private JTextField receiverEmailField;
    private JTextArea messageArea;
    private JPanel messagesPanel;

    public ChatPage(User currentUser, FileManager fileManager) {
        this.currentUser = currentUser;
        this.fileManager = fileManager;

        setTitle("Chat");
        setSize(850, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
        setVisible(true);
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(255, 240, 245));

        JPanel northPanel = new JPanel(new BorderLayout());
        northPanel.setBackground(new Color(255, 240, 245));

        JLabel title = new JLabel("Chat", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setForeground(new Color(200, 70, 130));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));

        receiverEmailField = new JTextField();
        receiverEmailField.setBorder(BorderFactory.createTitledBorder("Receiver Email"));

        JPanel emailPanel = new JPanel(new BorderLayout());
        emailPanel.setBackground(new Color(255, 240, 245));
        emailPanel.setBorder(BorderFactory.createEmptyBorder(5, 80, 15, 80));
        emailPanel.add(receiverEmailField, BorderLayout.CENTER);

        northPanel.add(title, BorderLayout.NORTH);
        northPanel.add(emailPanel, BorderLayout.CENTER);

        messagesPanel = new JPanel();
        messagesPanel.setLayout(new BoxLayout(messagesPanel, BoxLayout.Y_AXIS));
        messagesPanel.setBackground(new Color(255, 240, 245));
        messagesPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JScrollPane scrollPane = new JScrollPane(messagesPanel);
        scrollPane.setBorder(null);

        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setBackground(new Color(255, 250, 252));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        messageArea = new JTextArea(2, 20);
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        messageArea.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton sendButton = new JButton("Send");
        JButton viewButton = new JButton("View");
        JButton backButton = new JButton("Back");

        styleButton(sendButton, new Color(255, 105, 180));
        styleButton(viewButton, new Color(255, 160, 200));
        styleButton(backButton, new Color(200, 120, 180));

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(new Color(255, 250, 252));
        buttonPanel.add(sendButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(backButton);

        bottomPanel.add(new JScrollPane(messageArea), BorderLayout.CENTER);
        bottomPanel.add(buttonPanel, BorderLayout.EAST);

        mainPanel.add(northPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        sendButton.addActionListener(e -> sendMessage());
        viewButton.addActionListener(e -> viewConversation());

        backButton.addActionListener(e -> {
            new Dashboard(currentUser, fileManager);
            dispose();
        });
    }

    private void sendMessage() {
        String receiverEmail = receiverEmailField.getText().trim();
        String content = messageArea.getText().trim();

        if (receiverEmail.isEmpty() || content.isEmpty()) {
            PinkMessage.showError(this, "Fill all fields.");
            return;
        }

        User receiver = fileManager.findUserByEmail(receiverEmail);

        if (receiver == null) {
            PinkMessage.showError(this, "User not found.");
            return;
        }

        if (receiver.equals(currentUser)) {
            PinkMessage.showError(this, "You cannot send a message to yourself.");
            return;
        }

        Conversation conversation = fileManager.findOrCreateConversation(currentUser, receiver);
        Message message = new Message(currentUser, receiver, content);

        conversation.addMessage(message);
        fileManager.saveAllConversations(fileManager.getConversations());

        messageArea.setText("");
        loadConversation(conversation);
    }

    private void viewConversation() {
        String receiverEmail = receiverEmailField.getText().trim();

        if (receiverEmail.isEmpty()) {
            PinkMessage.showError(this, "Enter receiver email first.");
            return;
        }

        User receiver = fileManager.findUserByEmail(receiverEmail);

        if (receiver == null) {
            PinkMessage.showError(this, "User not found.");
            return;
        }

        Conversation conversation = fileManager.findOrCreateConversation(currentUser, receiver);
        loadConversation(conversation);
    }

    private void loadConversation(Conversation conversation) {
        messagesPanel.removeAll();

        if (conversation.getMessages().isEmpty()) {
            JLabel empty = new JLabel("No messages yet.", SwingConstants.CENTER);
            empty.setFont(new Font("Arial", Font.BOLD, 16));
            empty.setForeground(new Color(200, 70, 130));
            messagesPanel.add(empty);
        }

        for (Message message : conversation.getMessages()) {
            boolean isMe = message.getSender().equals(currentUser);

            JLabel text = new JLabel("<html><div style='width:220px;'>" + message.getContent() + "</div></html>");
            text.setFont(new Font("Arial", Font.PLAIN, 14));

            JPanel bubble = new JPanel(new BorderLayout());
            bubble.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

            if (isMe) {
                bubble.setBackground(new Color(255, 105, 180));
                text.setForeground(Color.WHITE);
            } else {
                bubble.setBackground(new Color(255, 220, 235));
                text.setForeground(new Color(80, 40, 60));
            }

            bubble.add(text, BorderLayout.CENTER);

            JPanel wrapper = new JPanel(new BorderLayout());
            wrapper.setBackground(new Color(255, 240, 245));

            if (isMe) {
                wrapper.add(bubble, BorderLayout.EAST);
            } else {
                wrapper.add(bubble, BorderLayout.WEST);
            }

            messagesPanel.add(wrapper);
            messagesPanel.add(Box.createVerticalStrut(10));

            if (message.getReceiver().equals(currentUser)) {
                message.markAsRead();
            }
        }

        fileManager.saveAllConversations(fileManager.getConversations());

        messagesPanel.revalidate();
        messagesPanel.repaint();
    }

    private void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
    }
}