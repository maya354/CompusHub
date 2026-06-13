package Controller;

import Model.User;
import Model.FileManager;

public class CreateUser {
    private User u;
    private FileManager fileManager;

    public CreateUser(User u, FileManager fileManager) {
        this.u = u;
        this.fileManager = fileManager;
    }

    public void create() {
        if (isEmailUsed()) {
            return;
        }

        u.setID();
        fileManager.saveUser(u);
    }

    public boolean isEmailUsed() {
        for (User user : fileManager.readUsers()) {
            if (user.getEmail().equals(u.getEmail())) {
                return true;
            }
        }
        return false;
    }

    public User getUser() {
        return u;
    }
}