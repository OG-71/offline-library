package offlinelibrary;

import offlinelibrary.db.Database;
import java.io.IOException;
import java.sql.SQLException;
import java.util.UUID;
import offlinelibrary.model.Folder;
import offlinelibrary.dao.FolderDao;

public class Main {
    public static void main(String[] args) throws SQLException, IOException {
        Database.initialise();
        System.out.println("Initialization Succeeded!!!");

        FolderDao fd = new FolderDao();
        String fID = UUID.randomUUID().toString();

        Folder pf = new Folder(fID, "Information Systems", null, null);
        fd.add(pf);

        Folder cf = new Folder(UUID.randomUUID().toString(), "Topic 1", null, pf.getID());
        fd.add(cf);

        pf.setName("Management Infomation Systems");
        fd.update(pf);

        for(Folder folder : fd.findAll()){
            System.out.println("===============Before Delete================");
            System.out.println(folder.getID() + " " + folder.getName() + " " + folder.getNoteID() + " " + folder.getParentID());
        }

        fd.delete(pf);

        for(Folder folder : fd.findAll()){
            System.out.println("===============After Delete================");
            System.out.println(folder.getID() + " " + folder.getName() + " " + folder.getNoteID() + " " + folder.getParentID());
        }
    }
}