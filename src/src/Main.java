import java.io.File;
public class Main {
    public static void main(String[] args) {
        String filePath = "resources" + File.separator + "notes.txt";
        NoteWriter noteWriter = new NoteWriter(filePath);
        noteWriter.run();
    }
}