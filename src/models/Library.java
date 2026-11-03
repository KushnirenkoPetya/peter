package models;

import java.util.ArrayList;
import java.util.List;

public class Library {

    private List<Book> books = new ArrayList<>();
    private List<Reader> readers = new ArrayList<>();
    private List<BookIssue> issues = new ArrayList<>();
    private List<Category> categories = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Книгу добавлено: " + book.getTitle());
    }

    public void registerReader(Reader reader) {
        readers.add(reader);
        System.out.println("Читателя зарегистрировано: " + reader.getFullName());
    }

    public void addCategory(Category category) {
        categories.add(category);
        System.out.println("Категорию добавлено: " + category.getName());
    }

    public void issueBook(int issueId, int readerId, int bookId,
                          String issueDate, String returnDate,
                          Librarian librarian) {

        Reader reader = findReader(readerId);
        Book book = findBook(bookId);

        if (reader == null || book == null) {
            System.out.println("Читатель или книга не найдены.");
            return;
        }

        if (!"Available".equals(book.getStatus())) {
            System.out.println("Книга уже выдана.");
            return;
        }

        book.markAsIssued();

        BookIssue issue = new BookIssue(
                issueId, readerId, bookId,
                issueDate, returnDate, "Issued"
        );

        issues.add(issue);
        librarian.approveBookIssue();

        System.out.println("Книга успешно выдана!");
    }

    public void returnBook(int issueId) {
        for (BookIssue issue : issues) {
            if (issue.getId() == issueId &&
                    "Issued".equals(issue.getStatus())) {

                issue.returnBook();

                Book book = findBook(issue.getBookId());

                if (book != null) {
                    book.markAsAvailable();
                }

                System.out.println("Книга успешно возвращена!");
                return;
            }
        }

        System.out.println("Активная выдача не найдена.");
    }

    public void showBooks() {
        System.out.println("\n--- Список книг ---");

        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void showReaders() {
        System.out.println("\n--- Список читателей ---");

        for (Reader reader : readers) {
            System.out.println(reader);
        }
    }

    private Book findBook(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    private Reader findReader(int id) {
        for (Reader reader : readers) {
            if (reader.getId() == id) {
                return reader;
            }
        }
        return null;
    }
}
