package Controller;

import Model.User;
import Model.FileManager;

import java.util.ArrayList;

public class UpdateUser {

    private User updatedUser;
    private FileManager fileManager;

    public UpdateUser(User updatedUser, FileManager fileManager) {
        this.updatedUser = updatedUser;
        this.fileManager = fileManager;
    }

    public boolean update() {
        ArrayList<User> users = fileManager.readUsers();
        boolean updated = false;

        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getID() == updatedUser.getID()) {
                users.set(i, updatedUser);
                updated = true;
            }
        }

        if (updated) {
            fileManager.saveAllUsers(users);
        }

        return updated;
    }
}