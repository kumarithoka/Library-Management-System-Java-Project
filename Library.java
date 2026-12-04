
import java.util.ArrayList;
import java.util.Scanner;

// 1. BOOK CLASS
class Book {

    private int bookId;
    private String title;
    private String author;
    private boolean available;

    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return available;
    }

    public boolean borrowBook() {
        if (available) {
            available = false;
            return true;
        }
        return false;
    }

    public void returnBook() {
        available = true;
    }

    public void displayBookDetails() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Available: " + available);
        System.out.println("--------------------------");
    }
}


// 2. ABSTRACT USER CLASS
abstract class User {

    private int userId;
    private String name;
    private ArrayList<Book> borrowedBooks;

    public User(int userId, String name) {
        this.userId = userId;
        this.name = name;
        borrowedBooks = new ArrayList<>();
    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public abstract int getBorrowingLimit();

    public abstract void displayUserDetails();

    public void borrowBook(Book book) {

        if (borrowedBooks.size() >= getBorrowingLimit()) {
            System.out.println("Borrowing limit reached!");
            return;
        }

        if (book.borrowBook()) {
            borrowedBooks.add(book);
            System.out.println("Book borrowed successfully!");
        } else {
            System.out.println("Book is already borrowed!");
        }
    }

    public void returnBook(int bookId) {

        for (Book book : borrowedBooks) {

            if (book.getBookId() == bookId) {
                book.returnBook();
                borrowedBooks.remove(book);
                System.out.println("Book returned successfully!");
                return;
            }
        }

        System.out.println("Book not borrowed by this user!");
    }

    public void displayBorrowedBooks() {

        if (borrowedBooks.isEmpty()) {
            System.out.println("No books borrowed.");
            return;
        }

        for (Book book : borrowedBooks) {
            book.displayBookDetails();
        }
    }
}


// 3. STUDENT CLASS
class Student extends User {

    public Student(int userId, String name) {
        super(userId, name);
    }

    @Override
    public int getBorrowingLimit() {
        return 3;
    }

    @Override
    public void displayUserDetails() {
        System.out.println("Student ID: " + getUserId());
        System.out.println("Student Name: " + getName());
        System.out.println("Borrowing Limit: " + getBorrowingLimit());
    }
}


// 4. FACULTY CLASS
class Faculty extends User {

    public Faculty(int userId, String name) {
        super(userId, name);
    }

    @Override
    public int getBorrowingLimit() {
        return 5;
    }

    @Override
    public void displayUserDetails() {
        System.out.println("Faculty ID: " + getUserId());
        System.out.println("Faculty Name: " + getName());
        System.out.println("Borrowing Limit: " + getBorrowingLimit());
    }
}


// 5. MAIN LIBRARY CLASS
public class Library {

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>();

    public void addBook(Book book) {

        for (Book b : books) {
            if (b.getBookId() == book.getBookId()) {
                System.out.println("Book ID already exists!");
                return;
            }
        }

        books.add(book);
        System.out.println("Book added successfully!");
    }

    public void registerUser(User user) {

        for (User u : users) {
            if (u.getUserId() == user.getUserId()) {
                System.out.println("User ID already exists!");
                return;
            }
        }

        users.add(user);
        System.out.println("User registered successfully!");
    }

    private Book findBook(int id) {

        for (Book book : books) {
            if (book.getBookId() == id) {
                return book;
            }
        }

        return null;
    }

    private User findUser(int id) {

        for (User user : users) {
            if (user.getUserId() == id) {
                return user;
            }
        }

        return null;
    }

    public void displayAllBooks() {

        if (books.isEmpty()) {
            System.out.println("No books found!");
            return;
        }

        for (Book book : books) {
            book.displayBookDetails();
        }
    }

    public void displayAvailableBooks() {

        for (Book book : books) {
            if (book.isAvailable()) {
                book.displayBookDetails();
            }
        }
    }

    public void displayBorrowedBooks() {

        for (Book book : books) {
            if (!book.isAvailable()) {
                book.displayBookDetails();
            }
        }
    }

    public void borrowBook(int userId, int bookId) {

        User user = findUser(userId);
        Book book = findBook(bookId);

        if (user == null || book == null) {
            System.out.println("Invalid User ID or Book ID!");
            return;
        }

        user.borrowBook(book);
    }

    public void returnBook(int userId, int bookId) {

        User user = findUser(userId);

        if (user == null) {
            System.out.println("User not found!");
            return;
        }

        user.returnBook(bookId);
    }

    public void displayUserBorrowedBooks(int userId) {

        User user = findUser(userId);

        if (user == null) {
            System.out.println("User not found!");
            return;
        }

        user.displayBorrowedBooks();
    }

    public void displayAllUsers() {

        for (User user : users) {
            user.displayUserDetails();
            System.out.println("--------------------------");
        }
    }


    // MAIN METHOD
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        int choice;

        do {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Register Student");
            System.out.println("3. Register Faculty");
            System.out.println("4. Display All Books");
            System.out.println("5. Display Available Books");
            System.out.println("6. Borrow Book");
            System.out.println("7. Return Book");
            System.out.println("8. Display Borrowed Books");
            System.out.println("9. Display User Borrowed Books");
            System.out.println("10. Display All Users");
            System.out.println("0. Exit");
            System.out.println("Welcome to library manageent system");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Book ID: ");
                    int bookId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    library.addBook(
                        new Book(bookId, title, author)
                    );
                    break;

                case 2:
                    System.out.print("Enter Student ID: ");
                    int studentId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String studentName = sc.nextLine();

                    library.registerUser(
                        new Student(studentId, studentName)
                    );
                    break;

                case 3:
                    System.out.print("Enter Faculty ID: ");
                    int facultyId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Faculty Name: ");
                    String facultyName = sc.nextLine();

                    library.registerUser(
                        new Faculty(facultyId, facultyName)
                    );
                    break;

                case 4:
                    library.displayAllBooks();
                    break;

                case 5:
                    library.displayAvailableBooks();
                    break;

                case 6:
                    System.out.print("Enter User ID: ");
                    int borrowUserId = sc.nextInt();

                    System.out.print("Enter Book ID: ");
                    int borrowBookId = sc.nextInt();

                    library.borrowBook(borrowUserId, borrowBookId);
                    break;

                case 7:
                    System.out.print("Enter User ID: ");
                    int returnUserId = sc.nextInt();

                    System.out.print("Enter Book ID: ");
                    int returnBookId = sc.nextInt();

                    library.returnBook(returnUserId, returnBookId);
                    break;

                case 8:
                    library.displayBorrowedBooks();
                    break;

                case 9:
                    System.out.print("Enter User ID: ");
                    int searchUserId = sc.nextInt();

                    library.displayUserBorrowedBooks(searchUserId);
                    break;

                case 10:
                    library.displayAllUsers();
                    break;

                case 0:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}
