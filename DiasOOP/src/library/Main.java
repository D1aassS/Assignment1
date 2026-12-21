package library;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Book book1 = new Book();
        Book book2 = new Book("Kan men ter", "Abdizhamal Nurpeyisov", 412, true);
        System.out.print("Title: ");
        String title = scanner.nextLine();
        System.out.print("Author: ");
        String author = scanner.nextLine();
        System.out.print("Price: ");
        double price = Double.parseDouble(scanner.nextLine());
        Book book3 = new Book(title, author, price, true);
        book1.displayInfo();
        book1.setTitle("Abai Zholy");
        book1.setAuthor("Mukhtar Auezov");
        book1.setPrice(7000);
        book1.displayInfo();
        System.out.println("Price of " + book2.getTitle() + ": " + book2.getPrice());
        System.out.println("Borrowed: " + book1.borrow());
        book1.giveBack();
        book1.displayInfo();
        System.out.println("Members");
        Client client1 = new Client();
        Client client2 = new Client("Dias", 0, 0, true);
        client1.Info();
        client1.setName("Asylkhan");
        client1.addBook();
        client1.Info();

        System.out.println("Loans");
        Loan emptyLoan = new Loan();
        emptyLoan.showInfo();

        Loan loan = new Loan(client2, book2, 20, false);
        System.out.println("Loan started: " + loan.startLoan());
        client2.setBudget(300);
        loan.showInfo();
        client2.payFine(300);
        loan.closeLoan();
        loan.showInfo();
        client2.Info();
        System.out.println("Can borrow after paying: " + client2.canBorrow());

        Book[] books = {book1, book2, book3};
        for (Book book : books) {
            book.displayInfo();
        }
        System.out.println("Total books created: " + Book.getTotalBooks());
        scanner.close();
    }
}