package offlinelibrary.model;

public class FileRecord {
    private final String id;
    private String title;
    private String noteID;
    private String folderID;
    private String copyPath;
    private final String hash;

    public FileRecord(String id, String title, String noteID, String folderID, String copyPath, String hash){
        this.id = id;
        this.title = title;
        this.noteID = noteID;
        this.folderID = folderID;
        this.copyPath = copyPath;
        this.hash = hash;
    }

    public void setTitle(String title) { this.title = title; }
    public void setNoteID(String noteID) { this.noteID = noteID; }
    public void setCopyPath(String copyPath) { this.copyPath = copyPath; }
    public void setFolderID(String folderID) { this.folderID = folderID; }
    public String getTitle() { return this.title; }
    public String getNoteID() { return this.noteID; }
    public String getFolderID() { return this.folderID; }
    public String getId() { return id; }
    public String getCopyPath() { return this.copyPath; }
    public String getHash() { return this.hash; }

    @Override
    public String toString() { return title; }
}