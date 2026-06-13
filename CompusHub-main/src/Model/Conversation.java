package Model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Conversation implements Serializable {

    private static final long serialVersionUID = 1L;
    private static int idCounter = 1;

    private int id;
    private User userA;
    private User userB;
    private List<Message> messages;

    public Conversation(User userA, User userB) {
        this.id = idCounter++;
        this.userA = userA;
        this.userB = userB;
        this.messages = new ArrayList<>();
    }

    public boolean involves(User u1, User u2) {
        return (userA.equals(u1) && userB.equals(u2))
                || (userA.equals(u2) && userB.equals(u1));
    }

    public void addMessage(Message message) {
        messages.add(message);
    }

    public List<Message> getMessages() { return messages; }
    public int getId() { return id; }
    public User getUserA() { return userA; }
    public User getUserB() { return userB; }
}