package Model;

import java.io.*;
import java.util.ArrayList;

public class FileManager {

    private ArrayList<User> users;
    private ArrayList<Post> posts;
    private ArrayList<Conversation> conversations;
    private ArrayList<FriendRequest> friendRequests;
    private ArrayList<Notification> notifications;

    private final String USERS_FILE = "users.dat";
    private final String POSTS_FILE = "posts.dat";
    private final String CONVERSATIONS_FILE = "conversations.dat";
    private final String FRIEND_REQUESTS_FILE = "friendRequests.dat";
    private final String NOTIFICATIONS_FILE = "notifications.dat";

    public FileManager() {
        users = loadUsers();
        posts = loadPosts();
        conversations = loadConversations();
        friendRequests = loadFriendRequests();
        notifications = loadNotifications();
    }

    public void saveUser(User user) {
        users.add(user);
        saveAllUsers(users);
    }

    public ArrayList<User> readUsers() {
        return users;
    }

    public void saveAllUsers(ArrayList<User> updatedUsers) {
        users = updatedUsers;
        saveToFile(USERS_FILE, users);
    }

    public void savePost(Post post) {
        posts.add(post);
        saveAllPosts(posts);
    }

    public ArrayList<Post> getPosts() {
        return posts;
    }

    public void saveAllPosts(ArrayList<Post> updatedPosts) {
        posts = updatedPosts;
        saveToFile(POSTS_FILE, posts);
    }

    public ArrayList<Conversation> getConversations() {
        return conversations;
    }

    public void saveAllConversations(ArrayList<Conversation> updatedConversations) {
        conversations = updatedConversations;
        saveToFile(CONVERSATIONS_FILE, conversations);
    }

    public Conversation findOrCreateConversation(User user1, User user2) {
        for (Conversation conversation : conversations) {
            if (conversation.involves(user1, user2)) {
                return conversation;
            }
        }

        Conversation newConversation = new Conversation(user1, user2);
        conversations.add(newConversation);
        saveAllConversations(conversations);
        return newConversation;
    }

    public User findUserByEmail(String email) {
        for (User user : users) {
            if (user.getEmail().equalsIgnoreCase(email)) {
                return user;
            }
        }
        return null;
    }

    public ArrayList<FriendRequest> getFriendRequests() {
        return friendRequests;
    }

    public void saveAllFriendRequests(ArrayList<FriendRequest> updatedRequests) {
        friendRequests = updatedRequests;
        saveToFile(FRIEND_REQUESTS_FILE, friendRequests);
    }

    public void addFriendRequest(FriendRequest request) {
        friendRequests.add(request);
        saveAllFriendRequests(friendRequests);
    }

    public ArrayList<Notification> getNotifications() {
        return notifications;
    }

    public void saveAllNotifications(ArrayList<Notification> updatedNotifications) {
        notifications = updatedNotifications;
        saveToFile(NOTIFICATIONS_FILE, notifications);
    }

    public void addNotification(Notification notification) {
        notifications.add(notification);
        saveAllNotifications(notifications);
    }

    private void saveToFile(String fileName, Object data) {
        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(fileName))) {
            output.writeObject(data);
        } catch (IOException e) {
            System.out.println("Error saving file: " + fileName);
            e.printStackTrace();
        }
    }

    private Object loadFromFile(String fileName) {
        File file = new File(fileName);

        if (!file.exists()) {
            return null;
        }

        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(file))) {
            return input.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return null;
        }
    }

    private ArrayList<User> loadUsers() {
        Object data = loadFromFile(USERS_FILE);
        if (data instanceof ArrayList<?>) return (ArrayList<User>) data;
        return new ArrayList<>();
    }

    private ArrayList<Post> loadPosts() {
        Object data = loadFromFile(POSTS_FILE);

        if (data instanceof ArrayList<?>) {
            ArrayList<Post> loadedPosts = (ArrayList<Post>) data;

            // 🔥 FIX: update nextId
            int maxId = 0;
            for (Post post : loadedPosts) {
                if (post.getId() > maxId) {
                    maxId = post.getId();
                }
            }

            // set nextId = maxId + 1
            try {
                java.lang.reflect.Field field = Post.class.getDeclaredField("nextId");
                field.setAccessible(true);
                field.setInt(null, maxId + 1);
            } catch (Exception e) {
                e.printStackTrace();
            }

            return loadedPosts;
        }

        return new ArrayList<>();
    }

    private ArrayList<Conversation> loadConversations() {
        Object data = loadFromFile(CONVERSATIONS_FILE);
        if (data instanceof ArrayList<?>) return (ArrayList<Conversation>) data;
        return new ArrayList<>();
    }

    private ArrayList<FriendRequest> loadFriendRequests() {
        Object data = loadFromFile(FRIEND_REQUESTS_FILE);
        if (data instanceof ArrayList<?>) return (ArrayList<FriendRequest>) data;
        return new ArrayList<>();
    }

    private ArrayList<Notification> loadNotifications() {
        Object data = loadFromFile(NOTIFICATIONS_FILE);
        if (data instanceof ArrayList<?>) return (ArrayList<Notification>) data;
        return new ArrayList<>();
    }
}