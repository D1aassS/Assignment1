package library;
public class Client {
    private String name;
    private int bookCount;
    private double budget;
    private static boolean active=true;
    public Client() {
    }
    public Client(String name, int bookCount, double budget, boolean active) {
        this.setName(name);
        this.setBookcount(bookCount);
        this.setBudget(budget);
        this.setActive(active);
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public int getBookcount() {
        return bookCount;
    }
    public void setBookcount(int bookCount) {
        this.bookCount = bookCount;
    }

    public double getBudget() {
        return budget;
    }
    public void setBudget(double budget) {
        this.budget = budget;
    }

    public boolean isActive() {
        return active;
    }
    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean canBorrow() {
        return active && budget == 0 && bookCount < 3;
    }

    public void addBook() {
        if (canBorrow()) {
            bookCount++;
        }
    }

    public void payFine(double amount) {
        if (amount > 0 && amount <= budget) {
            budget -= amount;
        } else {
            System.out.println("Put the right amount of money!");
        }
    }

    public void Info() {
        System.out.println(name + ", books: " + bookCount
                + ", active: " + active);
    }
}