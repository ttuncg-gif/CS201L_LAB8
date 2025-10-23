import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.*;

class Main {
    public static void main(String[] args) {
        ArrayList<Instrument> inventory = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        String inputFile = "instrument.csv";
        String errorFile = "error.txt";
        String reportFile = "report.txt";

        InventoryManager.readFile(inputFile, errorFile, inventory);
        System.out.println("Inventory loaded: " + inventory.size() + " items.\n");

        try (PrintWriter writer = new PrintWriter(new FileWriter(reportFile))) {
            int choice;
            do {
                System.out.println("\nMenu:");
                System.out.println("1. List all instruments");
                System.out.println("2. Find instruments by type");
                System.out.println("3. Find instruments by manufacturer");
                System.out.println("4. Exit");
                System.out.print("Enter choice: ");
                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        InventoryManager.listInstruments(inventory, writer);
                        System.out.println("Report updated: Full inventory listed.");
                        break;
                    case 2:
                        System.out.print("Enter instrument type to search: ");
                        String type = scanner.nextLine();
                        InventoryManager.findInstruments(inventory, type, writer);
                        System.out.println("Report updated: Instruments of type " + type + " listed.");
                        break;
                    case 3:
                        System.out.print("Enter manufacturer name to search: ");
                        String maker = scanner.nextLine();
                        InventoryManager.listManufacturers(inventory, maker, writer);
                        System.out.println("Report updated: Instruments by " + maker + " listed.");
                        break;
                    case 4:
                        System.out.println("Exiting program...");
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } while (choice != 4);

            scanner.close();
            System.out.println("Report saved to: " + reportFile);

        } catch (IOException e) {
            System.err.println("Could not write report: " + e.getMessage());
        }
    }
}
