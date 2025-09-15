//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        Book b1 = new Book("Коти-вояки", "Ерін Гантер");
        Book b2 = new Book("1984", "George Orwell");
        Book b3 = new Book("Місто", "Валер'ян Підмогильний");

        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);

        // Користувач та бібліотекар
        User user1 = new User("Аліса");
        User user2 = new User("Богдан");
        Librarian librarian = new Librarian("Олена");

        // Дії користувачів
        user1.takeBook(b1);
        user1.takeBook(b1, librarian);
        librarian.registerBook(b1, user1);

        user2.takeBook(b2, librarian);
        librarian.registerBook(b2, user2);

        // інформація про книги
        library.showBooks();
    }
}