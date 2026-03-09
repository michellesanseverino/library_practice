import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static LibraryService service;

    public static void main(String[] args) {

        // ── Seed data ────────────────────────────────────────────────────────
        Author author1 = new Author(1, "Machado de Assis",  LocalDate.of(1839,  6, 21));
        Author author2 = new Author(2, "Clarice Lispector", LocalDate.of(1920, 12, 10));
        Author author3 = new Author(3, "Jorge Amado",       LocalDate.of(1912,  8, 10));
        Author author4 = new Author(4, "J.R.R. Tolkien",    LocalDate.of(1892,  1,  3));

        Book book1 = new Book("Dom Casmurro",            1, author1, true, LocalDate.of(2020,  1, 10), LocalDate.of(2020,  1, 10), "Classic");
        Book book2 = new Book("The Hour of the Star",    2, author2, true, LocalDate.of(2021,  3,  5), LocalDate.of(2021,  3,  5), "Literary Fiction");
        Book book3 = new Book("Gabriela, Clove and Cinnamon", 3, author3, true, LocalDate.of(2019, 7, 22), LocalDate.of(2019, 7, 22), "Romance");
        Book book4 = new Book("The Lord of the Rings",   4, author4, true, LocalDate.now().minusDays(5), LocalDate.now().minusDays(5), "Fantasy");
        Book book5 = new Book("The Hobbit",              5, author4, true, LocalDate.now().minusDays(3), LocalDate.now().minusDays(3), "Fantasy");

        Library library = new Library();
        library.getAuthors().add(author1);
        library.getAuthors().add(author2);
        library.getAuthors().add(author3);
        library.getAuthors().add(author4);
        library.getBooks().add(book1);
        library.getBooks().add(book2);
        library.getBooks().add(book3);
        library.getBooks().add(book4);
        library.getBooks().add(book5);

        service = new LibraryService(library);

        // ── Main loop ────────────────────────────────────────────────────────
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║     Welcome to the Digital Library!  ║");
        System.out.println("╚══════════════════════════════════════╝");

        while (true) {
            printMainMenu();
            String option = scanner.nextLine().trim();

            switch (option) {
                case "1" -> listAvailableBooks();
                case "2" -> searchBooks();
                case "3" -> filterBooks();
                case "4" -> borrowBook();
                case "5" -> listCustomers();
                case "6" -> registerCustomer();
                case "7" -> viewCustomerHistory();
                case "0" -> {
                    System.out.println("\nThank you for using the Digital Library. Goodbye! 📚");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    // ── Menu ─────────────────────────────────────────────────────────────────

    static void printMainMenu() {
        System.out.println("\n══════════════════════════════");
        System.out.println("  MAIN MENU");
        System.out.println("══════════════════════════════");
        System.out.println("  1. List available books");
        System.out.println("  2. Search books (title/author)");
        System.out.println("  3. Filter books (genre/recent)");
        System.out.println("  4. Borrow a book");
        System.out.println("  5. List all customers");
        System.out.println("  6. Register new customer");
        System.out.println("  7. View customer loan history");
        System.out.println("  0. Exit");
        System.out.println("══════════════════════════════");
        System.out.print("> ");
    }

    // ── Book actions ─────────────────────────────────────────────────────────

    static void listAvailableBooks() {
        List<Book> books = service.getAvailableBooks();
        System.out.println();
        printBookTable("Available Books", books);
    }

    static void searchBooks() {
        System.out.print("\nEnter title or author to search: ");
        String query = scanner.nextLine().trim();

        if (query.isEmpty()) {
            System.out.println("Search query cannot be empty.");
            return;
        }

        List<Book> results = service.searchBooks(query);
        printBookTable("Search Results for \"" + query + "\"", results);
    }

    static void filterBooks() {
        System.out.println("\nFilter by:");
        System.out.println("  1. Genre");
        System.out.println("  2. Recently added (last 7 days)");
        System.out.print("> ");
        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1" -> {
                System.out.print("Enter genre: ");
                String genre = scanner.nextLine().trim();
                List<Book> results = service.filterByGenre(genre);
                printBookTable("Books in genre \"" + genre + "\"", results);
            }
            case "2" -> {
                List<Book> results = service.filterRecentBooks(7);
                printBookTable("Books added in the last 7 days", results);
            }
            default -> System.out.println("Invalid option.");
        }
    }

    static void borrowBook() {
        List<Book> available = service.getAvailableBooks();

        if (available.isEmpty()) {
            System.out.println("\nNo books are currently available.");
            return;
        }

        printBookTable("Available Books", available);

        System.out.print("\nEnter Book ID to borrow (0 to cancel): ");
        int bookId = readInt();
        if (bookId == 0) return;

        // Require a registered customer
        List<Customer> customers = service.getAllCustomers();
        if (customers.isEmpty()) {
            System.out.println("No customers registered yet. Please register a customer first (option 6).");
            return;
        }

        printCustomerTable(customers);
        System.out.print("\nEnter your Customer ID (0 to cancel): ");
        int customerId = readInt();
        if (customerId == 0) return;

        LibraryLoan loan = service.borrowBook(bookId, customerId);

        if (loan == null) {
            System.out.println("Book not found / unavailable, or customer ID not found.");
        } else {
            System.out.println("\n✔  Loan registered successfully!");
            System.out.println("   Book     : " + loan.getBook().getTitle());
            System.out.println("   Customer : " + loan.getCustomer().getName());
            System.out.println("   Date     : " + loan.getBorrowDate());
            System.out.println("   Return   : TBD");
        }
    }

    // ── Customer actions ─────────────────────────────────────────────────────

    static void listCustomers() {
        List<Customer> customers = service.getAllCustomers();
        System.out.println();
        printCustomerTable(customers);
    }

    static void registerCustomer() {
        System.out.print("\nFull name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) { System.out.println("Name cannot be empty."); return; }

        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        if (email.isEmpty()) { System.out.println("Email cannot be empty."); return; }

        Customer customer = service.registerCustomer(name, email);
        System.out.println("\n✔  Customer registered: " + customer);
    }

    static void viewCustomerHistory() {
        List<Customer> customers = service.getAllCustomers();
        if (customers.isEmpty()) {
            System.out.println("\nNo customers registered yet.");
            return;
        }

        printCustomerTable(customers);
        System.out.print("\nEnter Customer ID: ");
        int id = readInt();

        Customer customer = service.findCustomerById(id);
        if (customer == null) { System.out.println("Customer not found."); return; }

        List<LibraryLoan> loans = service.getLoansByCustomer(id);

        System.out.println("\n── Loan history for: " + customer.getName() + " ──────────────────");
        if (loans.isEmpty()) {
            System.out.println("  No loans found for this customer.");
            return;
        }

        System.out.printf("%-4s %-35s %-12s %-12s%n", "ID", "Book", "Borrowed", "Returned");
        System.out.println("─".repeat(66));
        for (LibraryLoan l : loans) {
            String returned = l.getReturnDate() != null ? l.getReturnDate().toString() : "Not yet";
            System.out.printf("%-4d %-35s %-12s %-12s%n",
                    l.getId(), l.getBook().getTitle(), l.getBorrowDate(), returned);
        }
        System.out.println("─".repeat(66));
    }

    // ── Helpers ──────────────────────────────────────────────────────────────

    static void printBookTable(String title, List<Book> books) {
        System.out.println("── " + title + " " + "─".repeat(Math.max(0, 44 - title.length())));
        if (books.isEmpty()) {
            System.out.println("  No books found.");
            return;
        }
        System.out.printf("%-4s %-32s %-20s %-15s %-5s%n", "ID", "Title", "Author", "Genre", "Avail");
        System.out.println("─".repeat(79));
        for (Book b : books) {
            System.out.printf("%-4d %-32s %-20s %-15s %-5s%n",
                    b.getId(), b.getTitle(), b.getAuthor(),
                    b.getGenre(), b.isAvailable() ? "Yes" : "No");
        }
        System.out.println("─".repeat(79));
    }

    static void printCustomerTable(List<Customer> customers) {
        System.out.println("── Registered Customers ───────────────────────────");
        if (customers.isEmpty()) {
            System.out.println("  No customers found.");
            return;
        }
        System.out.printf("%-4s %-25s %-30s%n", "ID", "Name", "Email");
        System.out.println("─".repeat(61));
        for (Customer c : customers) {
            System.out.printf("%-4d %-25s %-30s%n", c.getId(), c.getName(), c.getEmail());
        }
        System.out.println("─".repeat(61));
    }

    static int readInt() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}