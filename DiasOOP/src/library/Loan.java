package library;
public class Loan {
    private Client client;
    private Book book;
    private int days;
    private boolean returned;

    public Loan() {
        this(new Client(), new Book(), 0, false);
    }

    public Loan(Client client, Book book, int days, boolean returned) {
        this.setClient(client);
        this.setBook(book);
        this.setDays(days);
        this.setReturned(returned);
    }

    public Client getClient() {
        return client;
    }
    public void setClient(Client client) {
        this.client = client;
    }

    public Book getBook() {
        return book;
    }
    public void setBook(Book book) {
        this.book = book;
    }

    public int getDays() {
        return days;
    }
    public void setDays(int days) {
        this.days = days;
    }

    public boolean isReturned() {
        return returned;
    }
    public void setReturned(boolean returned) {
        this.returned = returned;
    }
    public boolean startLoan() {
        if (client.canBorrow() && book.borrow()) {
            client.addBook();
            return true;
        }
        return false;
    }

    public void closeLoan() {
        if (!returned) {
            returned = true;
            book.giveBack();
            if (client.getBookcount() > 0) {
                client.setBookcount(client.getBookcount() - 1);
            }
        }
    }

    public void showInfo() {
        System.out.println(client.getName() + " - " + book.getTitle()
                + ", days: " + days + ", returned: " + returned);
    }
}
