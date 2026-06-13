package search;

import Model.User;
import Model.FileManager;

import java.util.ArrayList;

public class SearchBySkill {

    private FileManager fileManager;

    public SearchBySkill(FileManager fileManager) {
        this.fileManager = fileManager;
    }

    public ArrayList<User> search(String skill) {
        ArrayList<User> result = new ArrayList<>();

        for (User user : fileManager.readUsers()) {
            if (user.getSkill() != null &&
                    user.getSkill().equalsIgnoreCase(skill)) {
                result.add(user);
            }
        }

        return result;
    }
}