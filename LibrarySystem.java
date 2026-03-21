import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class LibrarySystem {
    private List<Book> bookList;
    private Set<String> genreSet;
    private Map<Integer, Book> bookMap;

    public LibrarySystem() {
        bookList = new ArrayList<>();
        genreSet = new HashSet<>();
        bookMap = new HashMap<>();
    }

    public void addBook(Book book) {
        if (book == null) {
            System.out.println("Book cannot be null!");
            return;
        }
        if (bookMap.containsKey(book.getId())) {
            System.out.println("Book with ID " + book.getId() + " already exists.");
            return;
        }
        bookList.add(book);
        genreSet.add(book.getGenre());
        bookMap.put(book.getId(), book);
        System.out.println("Added: " + book);
    }

    public void removeBooksByKeyword(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            System.out.println("Keyword cannot be empty!");
            return;
        }

        Iterator<Book> iterator = bookList.iterator();
        while (iterator.hasNext()) {
            Book book = iterator.next();
            if (book.getTitle().contains(keyword)) {
                int bookId = book.getId();
                iterator.remove();
                bookMap.remove(bookId);
                System.out.println("Removed: " + book);
            }
        }
        updateGenreSet();
    }

    private void updateGenreSet() {
        genreSet.clear();
        for (Book book : bookList) {
            genreSet.add(book.getGenre());
        }
    }

    public void displayStatus() {
        System.out.println("\n===== Library Current Status =====");
        System.out.println("1. All Books (ArrayList):");
        for (Book book : bookList) {
            System.out.println("  " + book);
        }

        System.out.println("\n2. Unique Genres (HashSet):");
        for (String genre : genreSet) {
            System.out.println("  " + genre);
        }

        System.out.println("\n3. Books by ID (HashMap):");
        for (Map.Entry<Integer, Book> entry : bookMap.entrySet()) {
            System.out.println("  ID " + entry.getKey() + " -> " + entry.getValue());
        }
        System.out.println("===================================\n");
    }

    public static void main(String[] args) {
        LibrarySystem library = new LibrarySystem();

        library.addBook(new Book(101, "Java Programming", "Technology"));
        library.addBook(new Book(102, "Effective Java", "Technology"));
        library.addBook(new Book(103, "Harry Potter", "Fiction"));
        library.addBook(new Book(104, "The Lord of the Rings", "Fiction"));

        library.displayStatus();

        System.out.println("> Removing books with keyword 'Java'...");
        library.removeBooksByKeyword("Java");

        library.displayStatus();
    }
}