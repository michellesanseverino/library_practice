import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class LibraryService {

    private final Library library;
    private final List<Customer> customers = new ArrayList<>();

    public LibraryService(Library library) {
        this.library = library;
    }

    // ── Books ────────────────────────────────────────────────────────────────

    public List<Book> getAvailableBooks() {
        return library.getBooks().stream()
                .filter(Book::isAvailable)
                .collect(Collectors.toList());
    }

    public Book findBookById(int id) {
        return library.getBooks().stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(null);
    }

    /** Search books by title or author (case-insensitive) */
    public List<Book> searchBooks(String query) {
        String q = query.toLowerCase();
        return library.getBooks().stream()
                .filter(b -> b.getTitle().toLowerCase().contains(q)
                        || b.getAuthor().toLowerCase().contains(q))
                .collect(Collectors.toList());
    }

    /** Filter books by genre (case-insensitive) */
    public List<Book> filterByGenre(String genre) {
        String g = genre.toLowerCase();
        return library.getBooks().stream()
                .filter(b -> b.getGenre().toLowerCase().contains(g))
                .collect(Collectors.toList());
    }

    /** Filter books registered in the last N days */
    public List<Book> filterRecentBooks(int days) {
        LocalDate cutoff = LocalDate.now().minusDays(days);
        return library.getBooks().stream()
                .filter(b -> b.getRegistrationDate().isAfter(cutoff))
                .collect(Collectors.toList());
    }

    // ── Customers ────────────────────────────────────────────────────────────

    public List<Customer> getAllCustomers() {
        return customers;
    }

    public Customer findCustomerById(int id) {
        return customers.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Customer registerCustomer(String name, String email) {
        int id = customers.size() + 1;
        Customer customer = new Customer(id, name, email);
        customers.add(customer);
        return customer;
    }

    /** Returns all loans made by a specific customer */
    public List<LibraryLoan> getLoansByCustomer(int customerId) {
        return library.getLoans().stream()
                .filter(l -> l.getCustomer().getId() == customerId)
                .collect(Collectors.toList());
    }

    // ── Loans ────────────────────────────────────────────────────────────────

    public LibraryLoan borrowBook(int bookId, int customerId) {
        Book book = findBookById(bookId);
        Customer customer = findCustomerById(customerId);

        if (book == null || !book.isAvailable() || customer == null) {
            return null;
        }

        int loanId = library.getLoans().size() + 1;
        LibraryLoan loan = new LibraryLoan(loanId, book, customer, LocalDate.now());

        book.setAvailable(false);
        book.setLastUpdateDate(LocalDate.now());

        library.getLoans().add(loan);
        return loan;
    }
}