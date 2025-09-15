public class User extends Person {
    public User(String name) {
        super(name);
    }

    // Перевантаження (overloading): той самий метод із різними параметрами
    public void takeBook(Book book) {
        System.out.println(name + " Хоче взяти книгу " + book.getTitle());
    }

    public void takeBook(Book book, Librarian librarian) {
        System.out.println(name + " запитав бібліотекаря " + librarian.getName() + " щоб зареєструвати книжку " + book.getTitle());
    }
}
