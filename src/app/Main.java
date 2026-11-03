package app;

import models.Reader;
import models.Book;
import models.Librarian;
import models.SeniorLibrarian;
import models.Category;
import models.Library;

public class Main {

    public static void main(String[] args) {

        Library library = new Library();

        Reader reader = new Reader(
                1,
                "Petro Kushnirenko",
                "+380991112233",
                "ivan@gmail.com"
        );

        Book book = new Book(
                1,
                "Java Programming",
                "James Gosling",
                2020,
                1,
                "Available"
        );

        SeniorLibrarian librarian = new SeniorLibrarian(
                1,
                "Anna Ivanova",
                "anna@gmail.com",
                "Administrator",
                5
        );

        Category category = new Category(
                1,
                "Programming",
                "Books about programming"
        );

        System.out.println("ЭЛЕКТРОННАЯ БИБЛИОТЕКА");

        library.addCategory(category);
        library.registerReader(reader);
        library.addBook(book);

        System.out.println("\nИНФОРМАЦИЯ О БИБЛИОТЕКАРЕ");
        librarian.displaySeniorInfo();

        System.out.println("\n ВЫДАЧА КНИГИ ");

        library.issueBook(
                1,
                1,
                1,
                "2026-11-03",
                "2026-11-17",
                librarian
        );

        library.showBooks();

        System.out.println("\nВОЗВРАТ КНИГИ ");

        library.returnBook(1);

        library.showBooks();
        library.showReaders();

        System.out.println("\nПРОГРАММА ЗАВЕРШЕНА");
    }
}
