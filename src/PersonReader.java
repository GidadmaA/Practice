import javax.swing.JFileChooser;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * PersonReader
 * Opens a Person data file with JFileChooser and displays it
 * in neat columns using String.format.
 */
public class PersonReader {

    public static void main(String[] args) {
        System.out.println("=== Person Reader ===");

        // Open file chooser
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select a Person data file");
        int result = chooser.showOpenDialog(null);

        if (result != JFileChooser.APPROVE_OPTION) {
            System.out.println("No file selected. Exiting.");
            return;
        }

        File selected = chooser.getSelectedFile();
        Path filePath = selected.toPath();

        // Print header
        String headerFmt = "%-8s %-12s %-12s %-8s %4s%n";
        String rowFmt    = "%-8s %-12s %-12s %-8s %4s%n";

        System.out.printf(headerFmt, "ID#", "Firstname", "Lastname", "Title", "YOB");
        System.out.println("========================================================");

        // Read file and display rows
        try (BufferedReader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;  // skip empty lines
                String[] parts = line.split(",");
                if (parts.length < 5) {
                    System.out.println("[Skipping malformed line] " + line);
                    continue;
                }
                String id = parts[0].trim();
                String first = parts[1].trim();
                String last = parts[2].trim();
                String title = parts[3].trim();
                String yob = parts[4].trim();

                System.out.printf(rowFmt, id, first, last, title, yob);
            }
        } catch (IOException ex) {
            System.out.println("Error reading file: " + ex.getMessage());
        }
    }
}