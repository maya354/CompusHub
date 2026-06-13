package Model;

import java.io.Serializable;

public class Announcement extends Post implements Serializable {

    private static final long serialVersionUID = 1L;

    public Announcement(User author, String content) {
        super(author, content);
    }
}