package test.java;

import java.util.ArrayList;
import java.util.Scanner;

public class LibrarySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        System.out.println("PickMyBook!");

        while (true) {
            System.out.println("\n----- MENU -----");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Add User");
            System.out.println("4. Display All Users");
            System.out.println("5. Request Book");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: \n");
            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter Book Name: ");
                    String bookName = sc.nextLine();
                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();
                    System.out.print("Enter Quantity Available: ");
                    int qty = sc.nextInt();
                    sc.nextLine();

                    Book book = new Book(bookName, author, qty);
                    library.addBook(book);
                    break;

                case 2:
                    System.out.println("\n--- All Books in Library ---\n");
                    library.displayAllBooks();
                    break;

                case 3:
                    System.out.print("Enter User Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter User ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    User user = new User(name, id, email);
                    library.addUser(user);
                    break;

                case 4:
                    System.out.println("\n--- Registered Users ---\n");
                    library.displayAllUsers();
                    break;

                case 5:
                    System.out.print("Enter User ID: ");
                    int userId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Book Name: ");
                    String reqBook = sc.nextLine();
                    System.out.print("Enter Quantity Required: ");
                    int reqQty = sc.nextInt();
                    sc.nextLine();

                    library.requestBook(userId, reqBook, reqQty);
                    break;

                case 6:
                    System.out.println("Thank you for using the PickMyBook!!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Try again.....");
            }
        }
    }
}

class Book {
    String name;
    String author;
    int quantity;

    public Book(String name, String author, int quantity) {
        this.name = name;
        this.author = author;
        this.quantity = quantity;
    }

    public void display() {
        System.out.println("Book Name: " + name);
        System.out.println("Author: " + author);
        System.out.println("Available Quantity: " + quantity);
        System.out.println("-----------------------------");
    }
}


class User {
    String name;
    int id;
    String email;

    public User(String name, int id, String email) {
        this.name = name;
        this.id = id;
        this.email = email;
    }

    public void display() {
        System.out.println("User ID: " + id);
        System.out.println("User Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("-----------------------------");
    }
}


class Library {
    ArrayList<Book> books = new ArrayList<>();
    ArrayList<User> users = new ArrayList<>();

    // Add a new book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    // Add a new user
    public void addUser(User user) {
        users.add(user);
        System.out.println("User registered successfully!!");
    }

    // Display all books
    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available in the library.");
        } else {
            for (Book b : books) {
                b.display();
            }
        }
    }

    
    public void displayAllUsers() {
        if (users.isEmpty()) {
            System.out.println("No users registered yet.");
        } else {
            for (User u : users) {
                u.display();
            }
        }
    }

    
    public void requestBook(int userId, String bookName, int qtyRequired) {
        Book foundBook = null;
        User foundUser = null;

        for (Book b : books) {
            if (b.name.equalsIgnoreCase(bookName)) {
                foundBook = b;
                break;
            }
        }

        for (User u : users) {
            if (u.id == userId) {
                foundUser = u;
                break;
            }
        }

        if (foundBook == null) {
            System.out.println("\n❌ No book available with the name '" + bookName + "'.");
            return;
        }

        if (foundUser == null) {
            System.out.println("\n User not found! Please register first.");
            return;
        }

        if (foundBook.quantity >= qtyRequired) {
            foundBook.quantity -= qtyRequired;
            System.out.println("\n✅ Book request successful!");
            System.out.println(foundUser.name + " borrowed " + qtyRequired + " copy/copies of '" + foundBook.name + "'");
        } else {
            System.out.println("\n No book available or insufficient quantity. Only " + foundBook.quantity + " copy/copies left.");
        }
    }
}