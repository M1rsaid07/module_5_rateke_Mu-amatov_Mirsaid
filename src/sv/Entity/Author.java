package sv.Entity;

public class Author {
    private Integer id;
    private String name;
    private Integer birthYear;
    private String country;

    public Author() {}

    public Author(String name, Integer birthYear, String country) {
        this.name = name;
        this.birthYear = birthYear;
        this.country = country;
    }

    // GETTER & SETTER

    @Override
    public String toString() {
        return id + " | " + name + " | " + birthYear + " | " + country;
    }

    public void setId(Integer authorId) {

    }
}
