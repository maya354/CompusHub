package Model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class Post implements Serializable {

    private static final long serialVersionUID = 1L;
    private static int nextId = 1;

    private int id;
    private User author;
    private String content;
    private LocalDateTime createdAt;
    private ArrayList<Comment> comments;
    private ArrayList<Like> likes;

    public Post(User author, String content) {
        this.id = nextId++;
        this.author = author;
        this.content = content;
        this.createdAt = LocalDateTime.now();
        this.comments = new ArrayList<>();
        this.likes = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public User getAuthor() {
        return author;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public ArrayList<Comment> getComments() {
        return comments;
    }

    public ArrayList<Like> getLikes() {
        return likes;
    }

    public void addComment(Comment comment) {
        comments.add(comment);
    }

    public void likePost(User user) {
        Like like = new Like(user, this);
        if (!likes.contains(like)) {
            likes.add(like);
        }
    }

    public void unlikePost(User user) {
        likes.remove(new Like(user, this));
    }

    public int getLikeCount() {
        return likes.size();
    }
}