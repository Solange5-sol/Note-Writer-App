import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
public class NoteWriter {
    private final String filePath;
    private final Scanner scanner;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    public NoteWriter(String filePath) {
        this.filePath = filePath;
        this.scanner = new Scanner(System.in);
    }
    public void run() {
        System.out.println("Welcome to NoteWriter!");
        boolean running = true;
        while (running) {
            displayListOfQuestion();
            String choice = scanner.nextLine().trim();
            if (choice.equals("1")) {
                writeNote();
            } else if (choice.equals("2")) {
                readNotes();
            } else if (choice.equals("3")) {
                System.out.println("Goodbye");
                running = false;
            } else {
                System.out.println("Bad Choice.enter 1, 2, or 3.");
            }
        }
        scanner.close();
    }
    private void displayListOfQuestion() {
        System.out.println("\nlistOfQuestions:");
        System.out.println("1. Write a note");
        System.out.println("2. Read all notes");
        System.out.println("3. Exit");
        System.out.print("Choose an option: ");
    }
    private void writeNote() {
        System.out.println("Enter your note:");
        String note = scanner.nextLine();
        String timestamp = LocalDateTime.now().format(formatter);
        try {
            FileWriter file = new FileWriter(filePath, true); // append mode
            BufferedWriter buffer = new BufferedWriter(file);
            buffer.write(timestamp);
            buffer.newLine();
            buffer.write(note);
            buffer.newLine();
            buffer.write("----------------------");
            buffer.newLine();
            buffer.close();
            file.close();

            System.out.println("Note saved successfully.");
        } catch (IOException e) {
            System.out.println("Error writing note: " + e.getMessage());
        }
    }
    private void readNotes() {
        File file = new File(filePath);
        if (!file.exists()) {
            System.out.println("No notes found.");
            return;
        }
        System.out.println("\n--- Saved Notes ---");
        try {
            FileReader fr = new FileReader(filePath);
            BufferedReader br = new BufferedReader(fr);
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
            fr.close();
        } catch (IOException e) {
            System.out.println("Error : " + e.getMessage());
        }
        System.out.println("------------------\n");
    }
}