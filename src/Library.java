// Abstract parent class representing a generic library item
public abstract class LibraryItem {

    // Common attributes shared by all library items
    private int itemId;
    private String title;
    private boolean isAvailable;

    // Constructor used to initialize the library item
    public LibraryItem(int itemId, String title, boolean isAvailable) {
        this.itemId = itemId;
        this.title = title;
        this.isAvailable = isAvailable;
    }

    // Getter method to retrieve the item ID
    public int getItemId() {
        return itemId;
    }

    // Setter method to update the item ID
    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    // Getter method to retrieve the title
    public String getTitle() {
        return title;
    }

    // Setter method to update the title
    public void setTitle(String title) {
        this.title = title;
    }

    // Getter method to check if the item is available
    public boolean isAvailable() {
        return isAvailable;
    }

    // Setter method to update availability status
    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    // Method used when a user borrows the item
    public void borrowItem() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println(title + " has been borrowed.");
        } else {
            System.out.println(title + " is not available.");
        }
    }

    // Method used when a user returns the item
    public void returnItem() {
        if (!isAvailable) {
            isAvailable = true;
            System.out.println(title + " has been returned.");
        } else {
            System.out.println(title + " was not borrowed.");
        }
    }

    // Abstract method that must be implemented by subclasses
    public abstract void displayInfo();
}
