
package service;

import model.Book;
import model.Student;

public class LibraryService {
    private BookService bookService;
    private StudentService studentService;

    public LibraryService(BookService bookService,
                          StudentService studentService) {
        this.bookService = bookService;
        this.studentService = studentService;
    }

    public void issueBook(int bookId, int studentId) {
        Book book = bookService.searchBook(bookId);
        Student student = studentService.searchStudent(studentId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Book is already issued!");
            return;
        }

        book.setAvailable(false);
        System.out.println("Book issued successfully to "
                + student.getStudentName());
    }

    public void returnBook(int bookId) {
        Book book = bookService.searchBook(bookId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (book.isAvailable()) {
            System.out.println("This book was not issued!");
            return;
        }

        book.setAvailable(true);
        System.out.println("Book returned successfully!");
    }
}
