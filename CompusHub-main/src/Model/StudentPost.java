package Model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;

public class StudentPost extends Post implements Serializable {

    private static final long serialVersionUID = 1L;

    private String title;
    private ArrayList<String> tags;

    public StudentPost(User author, String title, String content, String... tags) {
        super(author, content);
        this.title = title;
        this.tags = new ArrayList<>(Arrays.asList(tags));
    }

    public String getTitle() { return title; }
    public ArrayList<String> getTags() { return tags; }

    public void setTitle(String title) {
        this.title = title;
    }

    public void addTag(String tag) {
        tags.add(tag);
    }

    public void removeTag(String tag) {
        tags.remove(tag);
    }
}