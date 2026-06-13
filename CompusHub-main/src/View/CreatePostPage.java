package View;

import Model.FileManager;
import Model.StudentPost;
import Model.User;

import javax.swing.*;
import java.awt.*;

public class CreatePostPage extends JFrame {

    private User currentUser;
    private FileManager fileManager;
    private JTextArea contentArea;

    public CreatePostPage(User currentUser, FileManager fileManager) {
        this.currentUser = currentUser;
        this.fileManager = fileManager;

        setTitle("Create Post");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
        setVisible(true);
    }

    private void initUI() {
        JPanel panel = new JPanel(new BorderLayout());

        contentArea = new JTextArea();

        JButton postButton = new JButton("Post");
        JButton backButton = new JButton("Back");

        panel.add(new JScrollPane(contentArea), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(postButton);
        bottomPanel.add(backButton);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        add(panel);

        postButton.addActionListener(e -> createPost());

        backButton.addActionListener(e -> {
            new Dashboard(currentUser, fileManager);
            dispose();
        });
    }

    private void createPost() {
        String content = contentArea.getText();

        if (content.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Write something first!");
            return;
        }

        // 👉 ask for title
        String title = JOptionPane.showInputDialog(this, "Enter title:");

        // 👉 ask for tags
        String tagsInput = JOptionPane.showInputDialog(this, "Enter tags (comma separated):");

        String[] tags = tagsInput.split(",");

        StudentPost post = new StudentPost(currentUser, title, content, tags);

        fileManager.savePost(post);

        JOptionPane.showMessageDialog(this, "Post created!");

        new Dashboard(currentUser, fileManager);
        dispose();
    }
}