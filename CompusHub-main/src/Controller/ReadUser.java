package Controller;

import Model.User;
import Model.FileManager;

public class ReadUser {
    private boolean loggedIn;
    private User user;
    private FileManager fileManager;

    public ReadUser(String email, String password, FileManager fileManager) {
        this.fileManager = fileManager;
        this.loggedIn = false;
        this.user = findUser(email, password);
        this.loggedIn = (this.user != null);
    }

    private User findUser(String email, String password) {
        for (User u : fileManager.readUsers()) {
            if (u.getEmail().equals(email) && u.getPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }

    public boolean isLoggedIn() {
        return loggedIn;
    }

    public User getUser() {
        return user;
    }
}