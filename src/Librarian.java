public class Librarian extends Person {
    public Librarian(String name) {
        super(name);
    }

    // Логіка реєстрації видачі книги
    public void registerBook(Book book, User user) {
        if (book.isAvailable()) {
            book.setAvailable(false);
            System.out.println("бібліотекар " + name + " зареєструвати це " + user.getName() + " взяти \"" + book.getTitle() + "\"");
        } else {
            System.out.println("Вибачте, \"" + book.getTitle() + "\" не в наявності.");
        }
    }
}
