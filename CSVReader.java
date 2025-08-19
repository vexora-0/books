import java.io.*;
import java.util.*;

// Reads books from CSV files
public class CSVReader {

    public boolean canRead(String filename) {
        File file = new File(filename);
        return file.exists() && file.canRead();
    }

    public ArrayList<Book> readBooks(String filename) {
        return readCSV(filename);
    }

    // Read CSV file
    public ArrayList<Book> readCSV(String filename) {
        ArrayList<Book> books = new ArrayList<Book>();

        try {
            Scanner scanner = new Scanner(new File(filename));

            // Skip header
            if (scanner.hasNextLine()) {
                String header = scanner.nextLine();
                if (!header.contains("Name")) {
                    Book book = parseBook(header);
                    if (book != null) {
                        books.add(book);
                    }
                }
            }

            // Read data
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                Book book = parseBook(line);
                if (book != null) {
                    books.add(book);
                }
            }

            scanner.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return books;
    }

    // Parse one line into Book
    private Book parseBook(String line) {
        try {
            String[] parts = splitLine(line);

            if (parts.length >= 7) {
                String name = parts[0].trim();
                String author = parts[1].trim();
                double rating = Double.parseDouble(parts[2].trim());
                int reviews = Integer.parseInt(parts[3].trim());
                int price = Integer.parseInt(parts[4].trim());
                int year = Integer.parseInt(parts[5].trim());
                String genre = parts[6].trim();

                return new Book(name, author, rating, reviews, price, year, genre);
            }
        } catch (Exception e) {
            // Skip bad lines
        }

        return null;
    }

    // Simple CSV splitter
    private String[] splitLine(String line) {
        ArrayList<String> result = new ArrayList<String>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);

            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                result.add(current.toString());
                current = new StringBuilder();
            } else {
                current.append(c);
            }
        }

        result.add(current.toString());
        return result.toArray(new String[0]);
    }
}
