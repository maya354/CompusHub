package Model;

public interface Communicable {

    void sendMessage(User receiver, String content);

    void deleteMessage(Message message);
}