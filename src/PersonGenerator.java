import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * PersonGenerator
 * Prompts the user to enter Person records and saves them
 * as a comma-delimited text file with one record per line:
 * ID, FirstName, LastName, Title, YearOfBirth
 */
public class PersonGenerator {

    private static class Person {
        String id;
        String first;
        String last;
        String title;
        int yob;

        Person(String id, String first, String last, String title, int yob) {
            this.id = id;
            this.first = first;
            this.last = last;
            this.title = title;
            this.yob = yob;
        }

        String toCSV() {
            return String.format("%s, %s, %s, %s, %d", id, first, last, title, yob);
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        List<Person> people = new ArrayList<>();

        System.out.println("=== Person Generator ===");
        boolean more = true;
        while (more) {
            String id = SafeInput.getRegExString(in, "Enter 6-digit ID", "^[0-9]{6}$");
            String first = SafeInput.getNonZeroLenString(in, "Enter first name");
            String last = SafeInput.getNonZeroLenString(in, "Enter last name");
            String title = SafeInput.getNonZeroLenString(in, "Enter title (e.g., Mr., Ms., Dr., Esq.)");
            int yob = SafeInput.getRangedInt(in, "Enter year of birth", 1000, 3000);

            people.add(new Person(id, first, last, title, yob));
            more = SafeInput.getYNConfirm(in, "Add another person?");
        }

        if (people.isEmpty()) {
            System.out.println("No records entered. Exiting without writing a file.");
            return;
        }

        String fileName = SafeInput.getNonZeroLenString(in, "Enter output filename (e.g., PersonTestData.txt)");
        Path outPath = Paths.get(fileName);

        try (BufferedWriter writer = Files.newBufferedWriter(outPath, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
            for (Person p : people) {
                writer.write(p.toCSV());
                writer.newLine();
            }
            System.out.println("Wrote " + people.size() + " record(s) to " + outPath.toAbsolutePath());
        } catch (IOException ex) {
            System.out.println("Error writing file: " + ex.getMessage());
        }
    }
}
