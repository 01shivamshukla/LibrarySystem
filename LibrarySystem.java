import java.util.ArrayList;
import java.util.Scanner;

// Book class
class Book {
    int id;
    String title;
    String author;
    boolean isIssued;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    void display() {
        System.out.println("ID: " + id + ", Title: " + title + ", Author: " + author + ", Issued: " + isIssued);
    }
}

// User class
class User {
    int userId;
    String name;
    ArrayList<Book> issuedBooks;

    public User(int userId, String name) {
        this.userId = userId;
        this.name = name;
        this.issuedBooks = new ArrayList<>();
    }

    void display() {
        System.out.println("User ID: " + userId + ", Name: " + name);
    }
}

// Library class
class Library {
    ArrayList<Book> books = new ArrayList<>();
    ArrayList<User> users = new ArrayList<>();

    void addBook(Book book) {
        books.add(book);
        System.out.println("✅ Book added.");
    }

    void addUser(User user) {
        users.add(user);
        System.out.println("✅ User registered.");
    }

    void viewBooks() {
        for (Book b : books) {
            b.display();
        }
    }

    void issueBook(int bookId, int userId) {
        Book book = findBook(bookId);
        User user = findUser(userId);

        if (book == null) {
            System.out.println("❌ Book not found.");
            return;
        }
        if (user == null) {
            System.out.println("❌ User not found.");
            return;
        }
        if (book.isIssued) {
            System.out.println("❌ Book is already issued.");
            return;
        }

        book.isIssued = true;
        user.issuedBooks.add(book);
        System.out.println("✅ Book issued to " + user.name);
    }

    void returnBook(int bookId, int userId) {
        User user = findUser(userId);

        if (user == null) {
            System.out.println("❌ User not found.");
            return;
        }

        for (Book book : user.issuedBooks) {
            if (book.id == bookId) {
                book.isIssued = false;
                user.issuedBooks.remove(book);
                System.out.println("✅ Book returned.");
                return;
            }
        }
        System.out.println("❌ Book not found in user's issued list.");
    }

    private Book findBook(int id) {
        for (Book b : books) {
            if (b.id == id) return b;
        }
        return null;
    }

    private User findUser(int id) {
        for (User u : users) {
            if (u.userId == id) return u;
        }
        return null;
    }
}

// Main class
public class LibrarySystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Library library = new Library();
        boolean running = true;

        while (running) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. Register User");
            System.out.println("3. View Books");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Book ID: ");
                    int bookId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Author: ");
                    String author = scanner.nextLine();
                    library.addBook(new Book(bookId, title, author));
                    break;
                case 2:
                    System.out.print("User ID: ");
                    int userId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("User Name: ");
                    String name = scanner.nextLine();
                    library.addUser(new User(userId, name));
                    break;
                case 3:
                    library.viewBooks();
                    break;
                case 4:
                    System.out.print("User ID: ");
                    int uid = scanner.nextInt();
                    System.out.print("Book ID: ");
                    int bid = scanner.nextInt();
                    library.issueBook(bid, uid);
                    break;
                case 5:
                    System.out.print("User ID: ");
                    int uidReturn = scanner.nextInt();
                    System.out.print("Book ID: ");
                    int bidReturn = scanner.nextInt();
                    library.returnBook(bidReturn, uidReturn);
                    break;
                case 6:
                    running = false;
                    System.out.println("Exiting. Goodbye!");
                    break;
                default:
                    System.out.println("❌ Invalid choice.");
            }
        }

        scanner.close();
    }
}
