package Task6;

public class Book {
    String title;
    String author;
    int yearPublished;

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", yearPublished=" + yearPublished +
                '}';
    }

    public Book(String title, String author, int yearPublished) {
this.title = title;
this.author = author;
this.yearPublished = yearPublished;

    }
public boolean isClassic() {
        return yearPublished < 2000;

    }
}