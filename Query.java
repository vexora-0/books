import java.util.ArrayList;
import java.util.Scanner;

// Handles all query operations with user interaction
public class Query {

    private BookOperations manager;
    private Scanner scanner;

    public Query(BookOperations manager) {
        this.manager = manager;
        this.scanner = new Scanner(System.in);
    }

    // Show all available options
    public void showMenu() {
        System.out.println("\n=== Book Query System ===");
        System.out.println("1. Count books by author");
        System.out.println("2. Show all authors");
        System.out.println("3. Show books by author");
        System.out.println("4. Show books with specific rating");
        System.out.println("5. Show book prices by author");
        System.out.println("6. Show all books");
        System.out.println("7. Exit");
        System.out.print("Choose an option (1-7): ");
    }

    // Handle user choice
    public void handleChoice(int choice) {
        switch (choice) {
            case 1:
                countBooksByAuthor();
                break;
            case 2:
                showAllAuthors();
                break;
            case 3:
                showBooksByAuthor();
                break;
            case 4:
                showBooksByRating();
                break;
            case 5:
                showBookPrices();
                break;
            case 6:
                showAllBooks();
                break;
            case 7:
                System.out.println("Thanks for using the system!");
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }

    // Task 1: Count books by author
    private void countBooksByAuthor() {
        System.out.print("Enter author name: ");
        String author = scanner.nextLine();
        int count = manager.countBooksByAuthor(author);
        System.out.println("Total books by " + author + ": " + count);
    }

    // Task 2: Show all authors
    private void showAllAuthors() {
        System.out.println("\nAll authors in the dataset:");
        ((BookManager) manager).printAuthors();
    }

    // Task 3: Show books by author
    private void showBooksByAuthor() {
        System.out.print("Enter author name: ");
        String author = scanner.nextLine();
        System.out.println("\nBooks by " + author + ":");
        ArrayList<String> books = manager.getBooksByAuthor(author);
        if (books.isEmpty()) {
            System.out.println("No books found by " + author);
        } else {
            ((BookManager) manager).printBookNames(books);
        }
    }

    // Task 4: Show books with rating
    private void showBooksByRating() {
        System.out.print("Enter rating (e.g., 4.7): ");
        try {
            double rating = scanner.nextDouble();
            scanner.nextLine(); // consume newline
            System.out.println("\nBooks with rating " + rating + ":");
            ArrayList<Book> books = manager.getBooksWithRating(rating);
            if (books.isEmpty()) {
                System.out.println("No books found with rating " + rating);
            } else {
                ((BookManager) manager).printBooksWithAuthors(books);
            }
        } catch (Exception e) {
            System.out.println("Invalid rating. Please enter a number.");
            scanner.nextLine(); // clear bad input
        }
    }

    // Task 5: Show book prices by author
    private void showBookPrices() {
        System.out.print("Enter author name: ");
        String author = scanner.nextLine();
        System.out.println("\nBook prices by " + author + ":");
        ArrayList<String> prices = manager.getBookPrices(author);
        if (prices.isEmpty()) {
            System.out.println("No books found by " + author);
        } else {
            ((BookManager) manager).printBookPrices(prices);
        }
    }

    // Task 6: Show all books
    private void showAllBooks() {
        System.out.println("\nAll books in the dataset:");
        ArrayList<Book> books = manager.getAllBooks();
        System.out.println("Total books: " + books.size());
        System.out.print("Do you want to see all books? (y/n): ");
        String choice = scanner.nextLine();
        if (choice.equalsIgnoreCase("y")) {
            for (Book book : books) {
                book.printDetails();
            }
        }
    }
}
