package offlinelibrary.dao;

import offlinelibrary.db.Database;
import offlinelibrary.model.Folder;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.List;
import java.util.ArrayList;

public class FolderDao {

    public void add(Folder folder) throws SQLException {
        String sql = "INSERT INTO folders (id, folder_name, note_id, parent_id) VALUES (?, ?, ?, ?)";//SQL INSERT statement
        try (Connection conn = Database.connect();// connects and prepares, in try-with-resources
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, folder.getID());
            ps.setString(2, folder.getName());
            ps.setString(3, folder.getNoteID());
            ps.setString(4, folder.getParentID());// sets the four values
            ps.executeUpdate();// runs it
        }
    }

    public List<Folder> findAll() throws SQLException {
        List<Folder> folders = new ArrayList<>();
        String sql = "SELECT id, folder_name, note_id, parent_id FROM folders";
        try (Connection conn = Database.connect();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                folders.add(new Folder(rs.getString("id"), rs.getString("folder_name"), rs.getString("note_id"), rs.getString("parent_id")));
            }
        }
        return folders;
    }

    public void update(Folder folder) throws SQLException {
        String sql = "UPDATE folders SET folder_name = ?, note_id = ?, parent_id = ? WHERE id = ?";
        try (Connection conn = Database.connect();// connects and prepares, in try-with-resources
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, folder.getName());
            ps.setString(2, folder.getNoteID());
            ps.setString(3, folder.getParentID());
            ps.setString(4, folder.getID());// sets the values
            ps.executeUpdate();// runs it
        }
    }

    public void delete(Folder folder) throws SQLException {
        String sql = "DELETE FROM folders WHERE id = ?";
        try (Connection conn = Database.connect();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, folder.getID());// sets the value
            ps.executeUpdate();// runs it
        }
    }
}