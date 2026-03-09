import java.time.LocalDate;

public class Book {
    private int id;
    private String title;
    private String author;
    private String genre;
    private boolean available = true;
    private LocalDate registrationDate;
    private LocalDate lastUpdateDate;

    public Book(String title, int id, Author author, boolean available,
                LocalDate registrationDate, LocalDate lastUpdateDate, String genre) {
        this.id = id;
        this.title = title;
        this.author = author.toString();
        this.available = available;
        this.registrationDate = registrationDate;
        this.lastUpdateDate = lastUpdateDate;
        this.genre = genre;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getGenre() { return genre; }
    public boolean isAvailable() { return available; }
    public LocalDate getRegistrationDate() { return registrationDate; }
    public LocalDate getLastUpdateDate() { return lastUpdateDate; }

    public void setAvailable(boolean available) { this.available = available; }
    public void setLastUpdateDate(LocalDate lastUpdateDate) { this.lastUpdateDate = lastUpdateDate; }
}