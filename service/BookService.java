
package service;

import model.Book;
import java.util.ArrayList;

public class BookService {
    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        if (searchBook(book.getId()) != null) {
            System.out.println("Book ID already exists!");
            return;
        }

        books.add(book);
        System.out.println("Book added successfully!");
    }

    public Book searchBook(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book book : books) {
            book.displayBook();
            System.out.println("------------------");
        }
    }
}
