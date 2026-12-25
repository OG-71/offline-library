package offlinelibrary.dao;

import offlinelibrary.db.Database;
import offlinelibrary.model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class UserDao {

    public void add(User user) throws SQLException {
        String sql = "INSERT INTO users (id, user_name, password_hash, hash_salt) VALUES (?, ?, ?, ?)";//SQL INSERT statement
        try (Connection conn = Database.connect();// connects and prepares, in try-with-resources
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getID());
            ps.setString(2, user.getUserName());
            ps.setString(3, user.getPasswordHash());
            ps.setString(4, user.getHashSalt());// sets the four values
            ps.executeUpdate();// runs it
        }
    }

    public User find() throws SQLException {
        String sql = "SELECT id, user_name, password_hash, hash_salt FROM users";
        try (Connection conn = Database.connect();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return new User(rs.getString("id"), rs.getString("user_name"), rs.getString("password_hash"), rs.getString("hash_salt"));
            }
        }
        return null;
    }

    public void update(User user) throws SQLException {
        String sql = "UPDATE users SET user_name = ?, password_hash = ?, hash_salt = ? WHERE id = ?";
        try (Connection conn = Database.connect();// connects and prepares, in try-with-resources
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getUserName());
            ps.setString(2, user.getPasswordHash());
            ps.setString(3, user.getHashSalt());
            ps.setString(4, user.getID());// sets the values
            ps.executeUpdate();// runs it
        }
    }
}