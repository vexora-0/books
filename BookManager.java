import java.util.ArrayList;

// Manages book operations
public class BookManager implements BookOperations {

    private ArrayList<Book> books;

    // Constructor with book list
    public BookManager(ArrayList<Book> bookList) {
        this.books = bookList;
    }

    // Constructor with CSV reader
    public BookManager(CSVReader reader, String filename) {
        this.books = reader.readBooks(filename);
    }

    public int countBooksByAuthor(String authorName) {
        int count = 0;
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(authorName)) {
                count++;
            }
        }
        return count;
    }

    public ArrayList<String> getAllAuthors() {
        ArrayList<String> authors = new ArrayList<String>();

        for (Book book : books) {
            String author = book.getAuthor();
            if (!authors.contains(author)) {
                authors.add(author);
            }
        }

        return authors;
    }

    public ArrayList<String> getBooksByAuthor(String authorName) {
        ArrayList<String> bookNames = new ArrayList<String>();

        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(authorName)) {
                bookNames.add(book.getName());
            }
        }

        return bookNames;
    }

    public ArrayList<Book> getBooksWithRating(double rating) {
        ArrayList<Book> result = new ArrayList<Book>();

        for (Book book : books) {
            if (book.getUserRating() == rating) {
                result.add(book);
            }
        }

        return result;
    }

    public ArrayList<String> getBookPrices(String authorName) {
        ArrayList<String> prices = new ArrayList<String>();

        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(authorName)) {
                prices.add(book.getName() + ": $" + book.getPrice());
            }
        }

        return prices;
    }

    public ArrayList<Book> getAllBooks() {
        return books;
    }

    // Print methods
    public void printAuthors() {
        ArrayList<String> authors = getAllAuthors();
        for (String author : authors) {
            System.out.println("- " + author);
        }
    }

    public void printBookNames(ArrayList<String> names) {
        for (String name : names) {
            System.out.println("- " + name);
        }
    }

    public void printBooksWithAuthors(ArrayList<Book> bookList) {
        for (Book book : bookList) {
            System.out.println("- " + book.getName() + " by " + book.getAuthor());
        }
    }

    public void printBookPrices(ArrayList<String> prices) {
        for (String price : prices) {
            System.out.println("- " + price);
        }
    }
}
