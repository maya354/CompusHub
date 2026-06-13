package Model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

public class Like implements Serializable {

    private static final long serialVersionUID = 1L;

    private User user;
    private Post post;
    private LocalDateTime date;

    public Like(User user, Post post) {
        this.user = user;
        this.post = post;
        this.date = LocalDateTime.now();
    }

    public User getUser() { return user; }
    public Post getPost() { return post; }
    public LocalDateTime getDate() { return date; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Like)) return false;
        Like like = (Like) o;
        return user.equals(like.user) && post.getId() == like.post.getId();
    }

    @Override
    public int hashCode() {
        return Objects.hash(user, post.getId());
    }
}