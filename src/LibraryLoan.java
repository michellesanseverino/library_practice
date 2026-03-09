import java.time.LocalDate;

public class LibraryLoan {
    private int id;
    private Book book;
    private Customer customer;
    private LocalDate borrowDate;
    private LocalDate returnDate;

    public LibraryLoan(int id, Book book, Customer customer, LocalDate borrowDate) {
        this.id = id;
        this.book = book;
        this.customer = customer;
        this.borrowDate = borrowDate;
        this.returnDate = null;
    }

    public int getId() { return id; }
    public Book getBook() { return book; }
    public Customer getCustomer() { return customer; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
}