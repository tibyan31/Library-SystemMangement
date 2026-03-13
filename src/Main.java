import java.util.ArrayList;
import java.util.Scanner;

// Main class that runs the Library Management System
public class Main {

    public static void main(String[] args) {

        // Scanner used to read user input from keyboard
        Scanner input = new Scanner(System.in);

        // ArrayList used to store all books in the library
        ArrayList<Book> books = new ArrayList<>();

        // Adding some sample books to the library when the program starts
        books.add(new Book(101, "Java Programming", "James Gosling", true));
        books.add(new Book(102, "OOP Basics", "John Smith", true));
        books.add(new Book(103, "Data Structures", "Mark Allen", true));

        int choice; // Variable to store the user's menu choice

        System.out.println("Welcome to the Library Management System!");

        // Loop keeps running until the user chooses option 6 (Exit)
        do {

            // Display menu options
            System.out.println("\n===== Library Menu =====");
            System.out.println("1. Display All Books");
            System.out.println("2. Borrow a Book");
            System.out.println("3. Return a Book");
            System.out.println("4. Add a New Book");
            System.out.println("5. Delete a Book");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            // Read user's menu choice
            choice = input.nextInt();
            input.nextLine(); // Clears newline from input buffer

            // Switch statement executes the chosen menu option
            switch (choice) {

                case 1:
                    // Display all books available in the library
                    displayAllBooks(books);
                    break;

                case 2:
                    // Borrow a book by entering its ID
                    borrowBook(books, input);
                    break;

                case 3:
                    // Return a borrowed book using its ID
                    returnBook(books, input);
                    break;

                case 4:
                    // Add a new book to the library
                    addBook(books, input);
                    break;

                case 5:
                    // Delete a book from the library using its ID
                    deleteBook(books, input);
                    break;

                case 6:
                    // Exit the system
                    System.out.println("Exiting system...");
                    break;

                default:
                    // If user enters an invalid menu option
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 6); // Loop stops when user selects Exit

        // Close the scanner to free system resources
        input.close();
    }


    // Method to display all books stored in the library
    public static void displayAllBooks(ArrayList<Book> books) {

        // Check if the book list is empty
        if (books.isEmpty()) {
            System.out.println("No books available in the library.");
        } else {

            System.out.println("\n===== Available Books =====");

            // Loop through all books and display their information
            for (Book book : books) {

                book.displayInfo();
                System.out.println("-------------------------");

            }
        }
    }


    // Method that allows a user to borrow a book
    public static void borrowBook(ArrayList<Book> books, Scanner input) {

        // Check if there are books in the library
        if (books.isEmpty()) {
            System.out.println("No books available to borrow.");
            return;
        }

        // Ask user to enter book ID
        System.out.print("Enter Book ID to borrow: ");
        int id = input.nextInt();

        boolean found = false; // Used to check if the book exists

        // Loop through the book list to find matching ID
        for (Book book : books) {

            if (book.getItemId() == id) {

                // Borrow the book using the method from LibraryItem
                book.borrowItem();
                found = true;
                break;

            }
        }

        // If book ID was not found
        if (!found) {
            System.out.println("Book not found.");
        }
    }


    // Method that allows a user to return a book
    public static void returnBook(ArrayList<Book> books, Scanner input) {

        // Check if the library has books
        if (books.isEmpty()) {
            System.out.println("No books available in the library.");
            return;
        }

        // Ask user for the book ID
        System.out.print("Enter Book ID to return: ");
        int id = input.nextInt();

        boolean found = false;

        // Search for the book using its ID
        for (Book book : books) {

            if (book.getItemId() == id) {

                // Call returnItem() method
                book.returnItem();
                found = true;
                break;

            }
        }

        // If the book was not found
        if (!found) {
            System.out.println("Book not found.");
        }
    }


    // Method that allows the user to add a new book
    public static void addBook(ArrayList<Book> books, Scanner input) {

        // Ask user for book ID
        System.out.print("Enter new Book ID: ");
        int id = input.nextInt();
        input.nextLine();

        // Ask user for book title
        System.out.print("Enter Book Title: ");
        String title = input.nextLine();

        // Ask user for author name
        System.out.print("Enter Author Name: ");
        String author = input.nextLine();

        // Add the new book to the ArrayList
        books.add(new Book(id, title, author, true));

        System.out.println("Book added successfully.");
    }


    // Method that deletes a book from the library
    public static void deleteBook(ArrayList<Book> books, Scanner input) {

        // Check if there are books to delete
        if (books.isEmpty()) {
            System.out.println("No books available to delete.");
            return;
        }

        // Ask user for the book ID
        System.out.print("Enter Book ID to delete: ");
        int id = input.nextInt();

        boolean found = false;

        // Loop through the list to find the book
        for (int i = 0; i < books.size(); i++) {

            if (books.get(i).getItemId() == id) {

                // Display message before removing
                System.out.println("Book \"" + books.get(i).getTitle() + "\" deleted successfully.");

                // Remove book from the list
                books.remove(i);

                found = true;
                break;

            }
        }

        // If book was not found
        if (!found) {
            System.out.println("Book not found.");
        }
    }
}