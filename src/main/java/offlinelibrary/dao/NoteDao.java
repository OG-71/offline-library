package offlinelibrary.dao;

import offlinelibrary.db.Database;
import offlinelibrary.model.Note;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.List;
import java.util.ArrayList;

public class NoteDao {

    public void add(Note note) throws SQLException {
        String sql = "INSERT INTO notes (id, title, details) VALUES (?, ?, ?)";//SQL INSERT statement
        try (Connection conn = Database.connect();// connects and prepares, in try-with-resources
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, note.getID());
            ps.setString(2, note.getTitle());
            ps.setString(3, note.getDetails());// sets the four values
            ps.executeUpdate();// runs it
        }
    }

    public List<Note> findAll() throws SQLException {
        List<Note> notes = new ArrayList<>();
        String sql = "SELECT id, title, details FROM notes";
        try (Connection conn = Database.connect();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                notes.add(new Note(rs.getString("id"), rs.getString("title"), rs.getString("details")));
            }
        }
        return notes;
    }

    public void update(Note note) throws SQLException {
        String sql = "UPDATE notes SET title = ?, details = ? WHERE id = ?";
        try (Connection conn = Database.connect();// connects and prepares, in try-with-resources
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, note.getTitle());
            ps.setString(2, note.getDetails());
            ps.setString(3, note.getID());// sets the values
            ps.executeUpdate();// runs it
        }
    }

    public void delete(Note note) throws SQLException {
        String sql = "DELETE FROM notes WHERE id = ?";
        try (Connection conn = Database.connect();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, note.getID());// sets the value
            ps.executeUpdate();// runs it
        }
    }
}