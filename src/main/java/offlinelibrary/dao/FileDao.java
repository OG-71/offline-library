package offlinelibrary.dao;

import offlinelibrary.db.Database;
import offlinelibrary.model.FileRecord;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.List;
import java.util.ArrayList;

public class FileDao {

    public void add(FileRecord file) throws SQLException {
        String sql = "INSERT INTO files (id, title, note_id, folder_id, copy_path, sha256_hash) VALUES (?, ?, ?, ?, ?, ?)";//SQL INSERT statement
        try (Connection conn = Database.connect();// connects and prepares, in try-with-resources
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, file.getID());
            ps.setString(2, file.getTitle());
            ps.setString(3, file.getNoteID());
            ps.setString(4, file.getFolderID());
            ps.setString(5, file.getCopyPath());
            ps.setString(6, file.getHash());// sets the four values
            ps.executeUpdate();// runs it
        }
    }

    public List<FileRecord> findAll() throws SQLException {
        List<FileRecord> files = new ArrayList<>();
        String sql = "SELECT id, title, note_id, folder_id, copy_path, sha256_hash FROM files";
        try (Connection conn = Database.connect();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                files.add(new FileRecord(rs.getString("id"), rs.getString("title"), rs.getString("note_id"), rs.getString("folder_id"), rs.getString("copy_path"), rs.getString("sha256_hash")));
            }
        }
        return files;
    }

    public void update(FileRecord file) throws SQLException {
        String sql = "UPDATE files SET title = ?, note_id = ?, folder_id = ?, copy_path = ? WHERE id = ?";
        try (Connection conn = Database.connect();// connects and prepares, in try-with-resources
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, file.getTitle());
            ps.setString(2, file.getNoteID());
            ps.setString(3, file.getFolderID());
            ps.setString(4, file.getCopyPath());
            ps.setString(5, file.getID());// sets the values
            ps.executeUpdate();// runs it
        }
    }

    public void delete(FileRecord file) throws SQLException {
        String sql = "DELETE FROM files WHERE id = ?";
        try (Connection conn = Database.connect();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, file.getID());// sets the value
            ps.executeUpdate();// runs it
        }
    }
}