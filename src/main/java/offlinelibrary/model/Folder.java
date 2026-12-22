package offlinelibrary.model;

public class Folder {
    private final String id;
    private String folderName;
    private String noteID;
    private String parentID;

    public Folder(String id, String folderName, String noteID, String parentID){
        this.id = id;
        this.folderName = folderName;
        this.noteID = noteID;
        this.parentID = parentID;
    }

    public void setName(String folderName) { this.folderName = folderName; }
    public void setNoteID(String noteID) { this.noteID = noteID; }
    public void setParentID(String parentID) { this.parentID = parentID; }
    public String getName() { return this.folderName; }
    public String getNoteID() { return this.noteID; }
    public String getParentID() { return this.parentID; }
    public String getID() { return id; }

    @Override
    public String toString() { return folderName; }
}