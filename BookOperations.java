import java.util.ArrayList;

// Interface for book operations
public interface BookOperations {
    int countBooksByAuthor(String authorName);

    ArrayList<String> getAllAuthors();

    ArrayList<String> getBooksByAuthor(String authorName);

    ArrayList<Book> getBooksWithRating(double rating);

    ArrayList<String> getBookPrices(String authorName);

    ArrayList<Book> getAllBooks();
}
