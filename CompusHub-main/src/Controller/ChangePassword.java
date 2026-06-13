package Controller;

import Model.User;
import Model.FileManager;

import java.util.ArrayList;

public class ChangePassword {
    private int userID;
    private String newPassword;
    private FileManager fileManager;

    public ChangePassword(int userID, String newPassword, FileManager fileManager) {
        this.userID = userID;
        this.newPassword = newPassword;
        this.fileManager = fileManager;
    }

    public boolean change() {
        boolean changed = false;

        ArrayList<User> users = fileManager.readUsers();

        for (int i = 0; i < users.size(); i++) {
            User u = users.get(i);
            if (u.getID() == userID) {
                u.setPassword(newPassword);
                users.set(i, u);
                changed = true;
            }
        }

        if (changed) {
            fileManager.saveAllUsers(users);
        }

        return changed;
    }
}