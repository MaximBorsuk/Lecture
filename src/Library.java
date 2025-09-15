import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();
    public static int totalBooks = 0;

    public void addBook(Book book) {
        books.add(book);
        totalBooks++;
        System.out.println(book.getTitle() + " додано до бібліотеки.");
    }

    public void showBooks() {
        System.out.println("\nБібліотечний фонд (" + totalBooks + " книжки):");
        for (Book book : books) {
            System.out.println(book);
        }
    }
}
