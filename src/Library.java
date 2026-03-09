import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books =  new ArrayList<>();
    private List<Author> authors =  new ArrayList<>();
    private List<LibraryLoan> loans =  new ArrayList<>();


    public List<Author> getAuthors() {
        return authors;
    }
    public void setAuthors(List<Author> authors) {
        this.authors = authors;
    }

    public List<Book> getBooks() {
        return books;
    }
    public void setBooks(List<Book> books) {
        this.books = books;
    }

    public List<LibraryLoan> getLoans() {
        return loans;
    }
    public void setLoans(List<LibraryLoan> loans) {
        this.loans = loans;
    }


}

