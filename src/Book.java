// Book class inherits from the abstract LibraryItem class
public class Book extends LibraryItem {

    // Attribute specific to Book
    private String author;

    // Constructor used to initialize book details
    // Calls the parent constructor using super()
    public Book(int itemId, String title, String author, boolean isAvailable) {
        super(itemId, title, isAvailable); // initialize attributes from LibraryItem
        this.author = author; // initialize author
    }

    // Getter method to retrieve the author name
    public String getAuthor() {
        return author;
    }

    // Setter method to update the author name
    public void setAuthor(String author) {
        this.author = author;
    }

    // Implementation of the abstract method from LibraryItem
    // This displays the book's information
    @Override
    public void displayInfo() {

        System.out.println("Book ID: " + getItemId());
        System.out.println("Title: " + getTitle());
        System.out.println("Author: " + author);
        System.out.println("Available: " + isAvailable());

    }
}
