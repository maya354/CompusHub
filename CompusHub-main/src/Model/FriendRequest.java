package Model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

public class FriendRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    public enum Status { PENDING, ACCEPTED, DECLINED }

    private static int idCounter = 1;

    private int id;
    private User sender;
    private User receiver;
    private Status status;
    private LocalDateTime sentAt;

    public FriendRequest(User sender, User receiver) {
        this.id = idCounter++;
        this.sender = sender;
        this.receiver = receiver;
        this.status = Status.PENDING;
        this.sentAt = LocalDateTime.now();
    }

    public void accept(List<User> senderFriends, List<User> receiverFriends) {
        this.status = Status.ACCEPTED;

        if (!senderFriends.contains(receiver)) {
            senderFriends.add(receiver);
        }

        if (!receiverFriends.contains(sender)) {
            receiverFriends.add(sender);
        }
    }

    public void decline() {
        this.status = Status.DECLINED;
    }

    public int getId() { return id; }
    public User getSender() { return sender; }
    public User getReceiver() { return receiver; }
    public Status getStatus() { return status; }
    public LocalDateTime getSentAt() { return sentAt; }
}