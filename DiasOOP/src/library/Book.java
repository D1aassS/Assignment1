package library;
public class Book {
    private static int totalBooks = 0;
    private String title;
    private String author;
    private double price;
    private boolean available;

    public Book() {
        totalBooks++;
    }
    public Book(String title, String author, double price, boolean available) {
        this.setTitle(title);
        this.setAuthor(author);
        this.setPrice(price);
        this.setAvailable(available);
        totalBooks++;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isAvailable() {
        return available;
    }
    public void setAvailable(boolean available) {
        this.available = available;
    }

    public boolean borrow() {
        if (!available) {
            return false;
        }
        available = false;
        return true;
    }

    public void giveBack() {
        available = true;
    }

    public void displayInfo() {
        System.out.println(title + " by " + author + ", " + "price "
                + price + ", available: " + available);
    }

    public static int getTotalBooks() {
        return totalBooks - 1;
    }
}