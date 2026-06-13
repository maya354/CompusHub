package View;

import Model.FileManager;
import Model.Post;
import Model.User;
import Model.StudentPost;
import Model.ProjectPost;
import Model.Announcement;
import Model.Comment;
import Model.Like;

import javax.swing.*;
import java.awt.*;

public class FeedPage extends JFrame {

    private User currentUser;
    private FileManager fileManager;
    private JPanel postsPanel;

    public FeedPage(User currentUser, FileManager fileManager) {
        this.currentUser = currentUser;
        this.fileManager = fileManager;

        setTitle("Media Feed - Student Platform");
        setSize(950, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
        setVisible(true);
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(255, 240, 245));

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(255, 105, 180));
        topBar.setPreferredSize(new Dimension(950, 65));

        JLabel title = new JLabel("  Student Media Feed");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.WHITE);

        JButton backButton = new JButton("Back");
        styleButton(backButton, new Color(255, 80, 120));

        topBar.add(title, BorderLayout.WEST);
        topBar.add(backButton, BorderLayout.EAST);

        postsPanel = new JPanel();
        postsPanel.setLayout(new BoxLayout(postsPanel, BoxLayout.Y_AXIS));
        postsPanel.setBackground(new Color(255, 240, 245));
        postsPanel.setBorder(BorderFactory.createEmptyBorder(25, 120, 25, 120));

        JScrollPane scrollPane = new JScrollPane(postsPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        mainPanel.add(topBar, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);

        backButton.addActionListener(e -> {
            new Dashboard(currentUser, fileManager);
            dispose();
        });

        loadFeed();
    }

    private void loadFeed() {
        postsPanel.removeAll();

        if (fileManager.getPosts().isEmpty()) {
            JLabel emptyLabel = new JLabel("No posts yet.", SwingConstants.CENTER);
            emptyLabel.setFont(new Font("Arial", Font.BOLD, 18));
            emptyLabel.setForeground(new Color(180, 70, 120));
            postsPanel.add(emptyLabel);
        } else {
            for (Post post : fileManager.getPosts()) {
                postsPanel.add(createPostCard(post));
                postsPanel.add(Box.createVerticalStrut(22));
            }
        }

        postsPanel.revalidate();
        postsPanel.repaint();
    }

    private JPanel createPostCard(Post post) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(new Color(255, 250, 252));
        card.setMaximumSize(new Dimension(720, 470));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 182, 193), 2),
                BorderFactory.createEmptyBorder(18, 18, 18, 18)
        ));

        JLabel header = new JLabel(getPostType(post) + "  •  Post ID: " + post.getId());
        header.setFont(new Font("Arial", Font.BOLD, 15));
        header.setForeground(new Color(200, 70, 130));

        JLabel author = new JLabel("By " + post.getAuthor().getFirstName() + " " + post.getAuthor().getLastName());
        author.setFont(new Font("Arial", Font.PLAIN, 13));
        author.setForeground(new Color(100, 80, 90));

        JPanel top = new JPanel(new GridLayout(2, 1));
        top.setBackground(new Color(255, 250, 252));
        top.add(header);
        top.add(author);

        JTextArea contentArea = new JTextArea(buildPostText(post));
        contentArea.setEditable(false);
        contentArea.setLineWrap(true);
        contentArea.setWrapStyleWord(true);
        contentArea.setFont(new Font("Arial", Font.PLAIN, 14));
        contentArea.setBackground(new Color(255, 250, 252));
        contentArea.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));

        JLabel likesLabel = new JLabel(
                "Likes: " + post.getLikeCount() +
                        (isLikedByCurrentUser(post) ? "  •  You liked this" : "  •  Not liked by you")
        );
        likesLabel.setFont(new Font("Arial", Font.BOLD, 13));
        likesLabel.setForeground(new Color(180, 60, 120));

        JTextArea commentsArea = new JTextArea(buildCommentsText(post));
        commentsArea.setEditable(false);
        commentsArea.setFont(new Font("Arial", Font.PLAIN, 12));
        commentsArea.setBackground(new Color(255, 235, 245));
        commentsArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel center = new JPanel(new BorderLayout());
        center.setBackground(new Color(255, 250, 252));
        center.add(contentArea, BorderLayout.NORTH);
        center.add(likesLabel, BorderLayout.CENTER);
        center.add(commentsArea, BorderLayout.SOUTH);

        JButton likeButton = new JButton(isLikedByCurrentUser(post) ? "Unlike" : "Like");
        JButton commentButton = new JButton("Comment");
        JButton editButton = new JButton("Edit");
        JButton deleteButton = new JButton("Delete");
        JButton deleteCommentButton = new JButton("Delete Comment");

        styleButton(likeButton, new Color(255, 105, 180));
        styleButton(commentButton, new Color(255, 182, 193));
        styleButton(editButton, new Color(255, 160, 200));
        styleButton(deleteButton, new Color(255, 80, 120));
        styleButton(deleteCommentButton, new Color(200, 120, 180));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        buttons.setBackground(new Color(255, 250, 252));
        buttons.add(likeButton);
        buttons.add(commentButton);
        buttons.add(editButton);
        buttons.add(deleteButton);
        buttons.add(deleteCommentButton);

        card.add(top, BorderLayout.NORTH);
        card.add(center, BorderLayout.CENTER);
        card.add(buttons, BorderLayout.SOUTH);

        likeButton.addActionListener(e -> toggleLike(post));
        commentButton.addActionListener(e -> addComment(post));
        editButton.addActionListener(e -> editPost(post));
        deleteButton.addActionListener(e -> deletePost(post));
        deleteCommentButton.addActionListener(e -> deleteComment(post));

        return card;
    }

    private String buildPostText(Post post) {
        if (post instanceof StudentPost) {
            StudentPost sp = (StudentPost) post;
            return "Title: " + sp.getTitle() + "\n\n" +
                    sp.getContent() + "\n\n" +
                    "Tags: " + sp.getTags();
        }

        if (post instanceof ProjectPost) {
            ProjectPost pp = (ProjectPost) post;
            return "Project: " + pp.getProjectTitle() + "\n\n" +
                    pp.getContent();
        }

        if (post instanceof Announcement) {
            return "Announcement:\n\n" + post.getContent();
        }

        return post.getContent();
    }

    private String buildCommentsText(Post post) {
        if (post.getComments().isEmpty()) {
            return "No comments yet.";
        }

        StringBuilder builder = new StringBuilder("Comments:\n");

        for (Comment comment : post.getComments()) {
            builder.append("ID ")
                    .append(comment.getId())
                    .append(" • ")
                    .append(comment.getAuthor().getFirstName())
                    .append(": ")
                    .append(comment.getContent())
                    .append("\n");
        }

        return builder.toString();
    }

    private String getPostType(Post post) {
        if (post instanceof StudentPost) return "Student Post";
        if (post instanceof ProjectPost) return "Project Post";
        if (post instanceof Announcement) return "Announcement";
        return "Post";
    }

    private boolean isLikedByCurrentUser(Post post) {
        for (Like like : post.getLikes()) {
            if (like.getUser().equals(currentUser)) {
                return true;
            }
        }
        return false;
    }

    private void toggleLike(Post post) {
        if (isLikedByCurrentUser(post)) {
            post.unlikePost(currentUser);
            JOptionPane.showMessageDialog(this, "Like removed!");
        } else {
            post.likePost(currentUser);
            JOptionPane.showMessageDialog(this, "Liked!");
        }

        fileManager.saveAllPosts(fileManager.getPosts());
        loadFeed();
    }

    private void addComment(Post post) {
        String text = JOptionPane.showInputDialog(this, "Enter your comment:");

        if (text == null || text.trim().isEmpty()) {
            return;
        }

        Comment comment = new Comment(currentUser, text.trim());
        post.addComment(comment);

        fileManager.saveAllPosts(fileManager.getPosts());

        JOptionPane.showMessageDialog(this, "Comment added!");
        loadFeed();
    }

    private void editPost(Post post) {
        if (!post.getAuthor().equals(currentUser)) {
            JOptionPane.showMessageDialog(this, "You can only edit your own posts!");
            return;
        }

        String newContent = JOptionPane.showInputDialog(this, "Enter new content:", post.getContent());

        if (newContent == null || newContent.trim().isEmpty()) {
            return;
        }

        post.setContent(newContent.trim());

        if (post instanceof StudentPost) {
            StudentPost sp = (StudentPost) post;
            String newTitle = JOptionPane.showInputDialog(this, "Enter new title:", sp.getTitle());

            if (newTitle != null && !newTitle.trim().isEmpty()) {
                sp.setTitle(newTitle.trim());
            }
        }

        fileManager.saveAllPosts(fileManager.getPosts());

        JOptionPane.showMessageDialog(this, "Post updated!");
        loadFeed();
    }

    private void deletePost(Post post) {
        if (!post.getAuthor().equals(currentUser)) {
            JOptionPane.showMessageDialog(this, "You can only delete your own posts!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this post?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        fileManager.getPosts().remove(post);
        fileManager.saveAllPosts(fileManager.getPosts());

        JOptionPane.showMessageDialog(this, "Post deleted!");
        loadFeed();
    }

    private void deleteComment(Post post) {
        String commentIdInput = JOptionPane.showInputDialog(this, "Enter Comment ID:");

        if (commentIdInput == null || commentIdInput.trim().isEmpty()) {
            return;
        }

        int commentId = Integer.parseInt(commentIdInput);

        for (Comment comment : post.getComments()) {
            if (comment.getId() == commentId) {

                if (!comment.getAuthor().equals(currentUser) && !post.getAuthor().equals(currentUser)) {
                    JOptionPane.showMessageDialog(this, "You can only delete your own comment or comments on your post!");
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to delete this comment?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );

                if (confirm != JOptionPane.YES_OPTION) {
                    return;
                }

                post.getComments().remove(comment);
                fileManager.saveAllPosts(fileManager.getPosts());

                JOptionPane.showMessageDialog(this, "Comment deleted!");
                loadFeed();
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "Comment not found!");
    }

    private void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
    }
}