package Model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Comment implements Serializable {

    private static final long serialVersionUID = 1L;
    private static int nextId = 1;

    private int id;
    private User author;
    private String content;
    private LocalDateTime createdAt;

    public Comment(User author, String content) {
        this.id = nextId++;
        this.author = author;
        this.content = content;
        this.createdAt = LocalDateTime.now();
    }

    public int getId() { return id; }
    public User getAuthor() { return author; }
    public String getContent() { return content; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setContent(String content) {
        this.content = content;
    }
}