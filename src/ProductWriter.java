import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class ProductWriter {
    public static void main(String[] args) {
        String[] productData = {
                "000001, Pipeweed, Long Bottom Leaf, 600.0",
                "000002, Lembas, Elven Wayfare Bread, 200.0",
                "000003, Wine, Woodland Elf Wine, 400.0",
                "000004, Mushrooms, Farmer Took’s Finest, 125.0",
                "000005, Mithril, Enchanted Dwarven Armor, 3000.0"
        };

        try (PrintWriter writer = new PrintWriter(new FileWriter("ProductTestData.txt"))) {
            for (String line : productData) {
                writer.println(line);
            }
            System.out.println("ProductTestData.txt created successfully!");
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}