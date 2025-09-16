import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ProductReader {
    public static void main(String[] args) {
        File file = new File("ProductTestData.txt");

        try (Scanner input = new Scanner(file)) {
            System.out.printf("%-6s | %-10s | %-25s | %-7s%n", "ID", "Name", "Description", "Cost");
            System.out.println("---------------------------------------------------------------");
            while (input.hasNextLine()) {
                String line = input.nextLine();
                String[] parts = line.split(",\\s*"); // split by comma and optional space

                String id = parts[0];
                String name = parts[1];
                String description = parts[2];
                double cost = Double.parseDouble(parts[3]);

                System.out.printf("%-6s | %-10s | %-25s | $%-7.2f%n", id, name, description, cost);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}