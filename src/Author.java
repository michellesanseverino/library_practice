import java.time.LocalDate;

public class Author {
    public int id;
    public String name;
    public LocalDate birthDate;

    public Author(int id, String name, LocalDate birthDate) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
    }

   @Override
    public String toString() {
        return name;
   }
}
