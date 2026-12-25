package offlinelibrary;

import java.security.NoSuchAlgorithmException;
import offlinelibrary.db.Database;
import java.io.IOException;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException, IOException, NoSuchAlgorithmException {
        Database.initialise();
        System.out.println("Initialization Succeeded!!!");
    }
}