import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Book Inventory System ===");
        System.out.println("Loading book data...");

        // Create CSV reader
        CSVReader reader = new CSVReader();
        String filename = "data.csv";

        // Check if file can be read
        if (!reader.canRead(filename)) {
            System.out.println("Error: Cannot read file " + filename);
            return;
        }

        // Create book manager
        BookOperations manager = new BookManager(reader, filename);

        // Check if data loaded
        if (manager.getAllBooks().isEmpty()) {
            System.out.println("No books loaded. Please check the data file.");
            return;
        }

        // Create query handler
        Query queryHandler = new Query(manager);
        Scanner scanner = new Scanner(System.in);

        // Main menu loop
        while (true) {
            queryHandler.showMenu();

            try {
                String input = scanner.nextLine();
                int choice = Integer.parseInt(input);

                if (choice == 7) {
                    queryHandler.handleChoice(choice);
                    break;
                }

                queryHandler.handleChoice(choice);

                // Wait for user to continue
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();

            } catch (Exception e) {
                System.out.println("Please enter a valid number (1-7).");
            }
        }

        scanner.close();
    }
}
