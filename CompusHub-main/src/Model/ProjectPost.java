package Model;

import java.io.Serializable;

public class ProjectPost extends Post implements Serializable {

    private static final long serialVersionUID = 1L;

    private String projectTitle;

    public ProjectPost(User author, String content, String projectTitle) {
        super(author, content);
        this.projectTitle = projectTitle;
    }

    public String getProjectTitle() { return projectTitle; }

    public void setProjectTitle(String projectTitle) {
        this.projectTitle = projectTitle;
    }
}