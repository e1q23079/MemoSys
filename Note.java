
// Load.java
// Responsible for loading todo items from a file
import java.io.*;

// Assuming a Todo class exists
public class Note {
    // The name of the file to load note from
    private static final String FILE_NAME = "note.txt";

    // Method to load note from the file
    public static String loadNote() {

        // Create a File object for the note file
        File file = new File(FILE_NAME);

        // If the file does not exist, return an empty list
        if (!file.exists()) {
            return "";
        }

        // Use StringBuilder to efficiently build the string of note
        StringBuilder sb = new StringBuilder();

        // Read the file and populate the note string
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line).append("\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return sb.toString();

    }

    // Method to save note to the file
    public static void saveNote(String note) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            bw.write(note);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
