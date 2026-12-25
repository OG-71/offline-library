package offlinelibrary.model;

public class User {
    private final String id;   // never changes
    private String userName;
    private String passwordHash;
    private String hashSalt;


    public User(String id, String userName, String passwordHash, String hashSalt) {
        this.id = id;
        this.userName = userName;
        this.passwordHash = passwordHash;
        this.hashSalt = hashSalt;
    }

    public String getPasswordHash() { return passwordHash; }
    public String getHashSalt() { return hashSalt; }
    public String getID() { return id; }
    public String getUserName() { return userName; }
    public void setHashSalt(String hashSalt) { this.hashSalt =  hashSalt; }
    public void setUserName(String userName) { this.userName = userName; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    @Override
    public String toString() { return userName; }
}