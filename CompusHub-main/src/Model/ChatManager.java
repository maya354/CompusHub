package Model;

import java.util.ArrayList;
import java.util.List;

public class ChatManager {

    private User currentUser;

    private List<Conversation> conversations;
    private List<FriendRequest> friendRequests;
    private List<Notification> notifications;

    public ChatManager(User currentUser) {
        this.currentUser = currentUser;
        this.conversations = new ArrayList<>();
        this.friendRequests = new ArrayList<>();
        this.notifications = new ArrayList<>();
    }

    public void sendMessage(User receiver, String content) {
        Message message = new Message(currentUser, receiver, content);

        Conversation conversation = findOrCreateConversation(currentUser, receiver);
        conversation.addMessage(message);

        notifications.add(new Notification(
                receiver,
                currentUser.getFirstName() + " sent you a message.",
                Notification.Type.MESSAGE
        ));
    }

    public void deleteMessage(Message message) {
        for (Conversation conversation : conversations) {
            conversation.getMessages().remove(message);
        }
    }

    private Conversation findOrCreateConversation(User user1, User user2) {
        for (Conversation conversation : conversations) {
            if (conversation.involves(user1, user2)) {
                return conversation;
            }
        }

        Conversation newConversation = new Conversation(user1, user2);
        conversations.add(newConversation);
        return newConversation;
    }

    public Conversation getConversation(User otherUser) {
        return findOrCreateConversation(currentUser, otherUser);
    }

    public List<Conversation> getAllConversations() {
        return conversations;
    }

    public void sendFriendRequest(User receiver) {
        friendRequests.add(new FriendRequest(currentUser, receiver));

        notifications.add(new Notification(
                receiver,
                currentUser.getFirstName() + " sent you a friend request.",
                Notification.Type.FRIEND_REQUEST
        ));
    }

    public void acceptFriendRequest(FriendRequest request) {
        request.accept(currentUser.getFriends(), request.getSender().getFriends());

        notifications.add(new Notification(
                request.getSender(),
                currentUser.getFirstName() + " accepted your friend request.",
                Notification.Type.FRIEND_ACCEPTED
        ));
    }

    public void declineFriendRequest(FriendRequest request) {
        request.decline();
    }

    public List<FriendRequest> getPendingRequests() {
        List<FriendRequest> pending = new ArrayList<>();

        for (FriendRequest request : friendRequests) {
            if (request.getReceiver().equals(currentUser)
                    && request.getStatus() == FriendRequest.Status.PENDING) {
                pending.add(request);
            }
        }

        return pending;
    }

    public List<Notification> getMyNotifications() {
        List<Notification> mine = new ArrayList<>();

        for (Notification notification : notifications) {
            if (notification.getRecipient().equals(currentUser)) {
                mine.add(notification);
            }
        }

        return mine;
    }

    public void markAllNotificationsRead() {
        for (Notification notification : getMyNotifications()) {
            notification.markAsRead();
        }
    }
}