import java.io.*;
import java.util.*;

public class InventoryManager {

    public static void readFile(String inputPath, String errorPath, ArrayList<Instrument> inventory) {
        try (BufferedReader reader = new BufferedReader(new FileReader(inputPath));
                BufferedWriter errorWriter = new BufferedWriter(new FileWriter(errorPath))) {

            String line = reader.readLine(); // Skip header line
            while ((line = reader.readLine()) != null) {
                String[] tokens = line.split(",");
                try {
                    if (tokens.length < 5)
                        throw new IllegalArgumentException("Incomplete record");

                    String type = tokens[0].trim();
                    String name = tokens[1].trim();
                    String manufacturer = tokens[2].trim();
                    int year = Integer.parseInt(tokens[3].trim());
                    int cost = Integer.parseInt(tokens[4].trim());

                    // If there are string instrument details
                    if (tokens.length > 5 && !tokens[5].isEmpty()) {
                        int strings = Integer.parseInt(tokens[5].trim());
                        int frets = Integer.parseInt(tokens[6].trim());
                        boolean bowed = tokens[7].trim().equals("1");
                        inventory
                                .add(new StringInstrument(type, name, manufacturer, year, cost, strings, frets, bowed));
                    } else {
                        inventory.add(new Instrument(type, name, manufacturer, year, cost));
                    }

                } catch (Exception e) {
                    errorWriter.write("Error: " + e.getMessage() + " — " + line + "\n");
                }
            }

        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }

    public static void listInstruments(ArrayList<Instrument> inventory, PrintWriter writer) {
        writer.write("\n\nFULL INVENTORY LIST\n");
        writer.write(String.format("%-20s%-20s%-20s%10s%10s%15s\n",
                "TYPE", "NAME", "MANUFACTURER", "YEAR", "COST $", "STRING INFO"));
        for (Instrument i : inventory) {
            i.printInstrument(writer);
            writer.write("\n");
        }
    }

    public static void findInstruments(ArrayList<Instrument> inventory, String typeQuery, PrintWriter writer) {
        boolean found = false;
        writer.write("\n\nINVENTORY OF TYPE: " + typeQuery + "\n");
        writer.write(String.format("%-20s%-20s%-20s%10s%10s%15s\n",
                "TYPE", "NAME", "MANUFACTURER", "YEAR", "COST $", "STRING INFO"));

        for (Instrument i : inventory) {
            if (i.getType().equalsIgnoreCase(typeQuery.trim())) {
                i.printInstrument(writer);
                writer.write("\n");
                found = true;
            }
        }
        if (!found)
            writer.write("No instruments found for type: " + typeQuery + "\n");
    }

    public static void listManufacturers(List<Instrument> inventory, String maker, PrintWriter writer) {
        boolean found = false;
        writer.write("\n\nINVENTORY FROM MAKER: " + maker + "\n");
        writer.write(String.format("%-20s%-20s%-20s%10s%10s%15s\n",
                "TYPE", "NAME", "MANUFACTURER", "YEAR", "COST $", "STRING INFO"));

        for (Instrument i : inventory) {
            if (i.getManufacturer().equalsIgnoreCase(maker.trim())) {
                i.printInstrument(writer);
                writer.write("\n");
                found = true;
            }
        }
        if (!found)
            writer.write("No instruments found by: " + maker + "\n");
    }
}
