
package main;

import model.Book;
import model.Student;
import service.BookService;
import service.StudentService;
import service.LibraryService;
import util.InputHelper;

public class Main {
    public static void main(String[] args) {

        BookService bookService = new BookService();
        StudentService studentService = new StudentService();

        LibraryService libraryService =
                new LibraryService(bookService, studentService);

        int choice;

        do {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");


            System.out.println("i am making changes overhere");

            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Register Student");
            System.out.println("5. Display All Students");
            System.out.println("6. Issue Book");
            System.out.println("7. Return Book");
            System.out.println("8. Exit");

            choice = InputHelper.readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    int bookId = InputHelper.readInt("Enter Book ID: ");
                    String title = InputHelper.readString("Enter Book Title: ");
                    String author = InputHelper.readString("Enter Author Name: ");

                    Book book = new Book(bookId, title, author);
                    bookService.addBook(book);
                    break;

                case 2:
                    bookService.displayAllBooks();
                    break;

                case 3:
                    int searchId = InputHelper.readInt("Enter Book ID: ");
                    Book foundBook = bookService.searchBook(searchId);

                    if (foundBook != null) {
                        foundBook.displayBook();
                    } else {
                        System.out.println("Book not found!");
                    }
                    break;

                case 4:
                    int studentId = InputHelper.readInt("Enter Student ID: ");
                    String studentName = InputHelper.readString("Enter Student Name: ");
                    String department = InputHelper.readString("Enter Department: ");

                    Student student = new Student(
                            studentId, studentName, department);

                    studentService.addStudent(student);
                    break;

                case 5:
                    studentService.displayAllStudents();
                    break;

                case 6:
                    int issueBookId = InputHelper.readInt("Enter Book ID: ");
                    int issueStudentId = InputHelper.readInt("Enter Student ID: ");

                    libraryService.issueBook(issueBookId, issueStudentId);
                    break;

                case 7:
                    int returnBookId = InputHelper.readInt("Enter Book ID: ");

                    libraryService.returnBook(returnBookId);
                    break;

                case 8:
                    System.out.println("Thank you for using Library Management System!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 8);
    }
}
