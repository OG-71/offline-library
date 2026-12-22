package offlinelibrary.model;

public class Note {
    private final String id;   // never changes
    private String title;
    private String details;

    public Note(String id, String title, String details) {
        this.id = id;
        this.title = title;
        this.details = details;
    }

    public String getDetails() { return details; }
    public String getID() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public void setDetails(String details) { this.details = details; }

    @Override
    public String toString() { return title; }
}