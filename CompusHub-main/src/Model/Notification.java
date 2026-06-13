package Model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Notification implements Serializable {

    private static final long serialVersionUID = 1L;

    public enum Type { FRIEND_REQUEST, MESSAGE, FRIEND_ACCEPTED }

    private static int idCounter = 1;

    private int id;
    private User recipient;
    private String message;
    private Type type;
    private boolean isRead;
    private LocalDateTime createdAt;

    public Notification(User recipient, String message, Type type) {
        this.id = idCounter++;
        this.recipient = recipient;
        this.message = message;
        this.type = type;
        this.isRead = false;
        this.createdAt = LocalDateTime.now();
    }

    public void markAsRead() {
        this.isRead = true;
    }

    public int getId() { return id; }
    public User getRecipient() { return recipient; }
    public String getMessage() { return message; }
    public Type getType() { return type; }
    public boolean isRead() { return isRead; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}