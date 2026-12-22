package offlinelibrary;

import offlinelibrary.db.Database;
import java.io.IOException;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException, IOException {
        Database.initialise();
        System.out.println("Initialization Succeeded!!!");
    }
}