package offlinelibrary.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class Database {
    private static final String URL = "jdbc:sqlite:library.db";

    public static Connection connect() throws SQLException {
        Connection conn = DriverManager.getConnection(URL); // opens a connection using URL
        try (Statement stmt = conn.createStatement()) {
            stmt.execute("PRAGMA foreign_keys = ON");
        } //runs the foreign_keys PRAGMA on the connection
        return conn;// returns the connection
    }

    public static void initialise() throws SQLException, IOException {
        String schema;
        try (InputStream in = Database.class.getResourceAsStream("/schema.sql")) {
            schema = new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
        String[] tables = schema.split(";");
        try (Connection conn = connect();
            Statement stmt = conn.createStatement()) {
            for (String table : tables) {
                if (!table.isBlank()) {
                    stmt.execute(table);
                }
            }
        }
    }
}