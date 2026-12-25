package offlinelibrary;

import offlinelibrary.util.HashUtil;
import java.security.NoSuchAlgorithmException;
import java.nio.file.Files;
import java.nio.file.Path;
import offlinelibrary.db.Database;
import java.io.IOException;
import java.sql.SQLException;
import java.util.UUID;
import offlinelibrary.model.Folder;
import offlinelibrary.dao.FolderDao;
import offlinelibrary.model.Note;
import offlinelibrary.dao.NoteDao;
import offlinelibrary.model.FileRecord;
import offlinelibrary.dao.FileDao;

public class Main {
    public static void main(String[] args) throws SQLException, IOException, NoSuchAlgorithmException {
        Database.initialise();
        System.out.println("Initialization Succeeded!!!");

        byte[] data = Files.readAllBytes(Path.of("text.txt"));
        String hash = HashUtil.sha256(data);

        FolderDao fd = new FolderDao();
        NoteDao nd = new NoteDao();
        FileDao fid = new FileDao();

        String fID = UUID.randomUUID().toString();
        String nID = UUID.randomUUID().toString();
        String fiID = UUID.randomUUID().toString();

        Note fNote = new Note(nID, "IS", "Information Systems help to keep info safe!!!");
        nd.add(fNote);
        
        Folder pf = new Folder(fID, "Information Systems", fNote.getID(), null);
        fd.add(pf);

        FileRecord fi1 = new FileRecord(fiID, "Topic 1", fNote.getID(), pf.getID(), "./text.txt", hash);
        fid.add(fi1);

        fi1.setTitle("Unit 1");
        fid.update(fi1);

        System.out.println("===============Before Delete================");
        for(FileRecord file : fid.findAll()){
            System.out.println(file.getID() + " " + file.getTitle() + " " + file.getNoteID() + " " + file.getFolderID() + " " + file.getCopyPath() + " " + file.getHash());
        }

        nd.delete(fNote);

        System.out.println("===============After Deleting Note================");
        for(FileRecord file : fid.findAll()){
            System.out.println(file.getID() + " " + file.getTitle() + " " + file.getNoteID() + " " + file.getFolderID() + " " + file.getCopyPath() + " " + file.getHash());
        }

        fd.delete(pf);

        System.out.println("===============After Deleting Folder================");
        for(FileRecord file : fid.findAll()){
            System.out.println(file.getID() + " " + file.getTitle() + " " + file.getNoteID() + " " + file.getFolderID() + " " + file.getCopyPath() + " " + file.getHash());
        }
    }
}