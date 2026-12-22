package Book;

public class Book {
    private BookRepository bookRepository;
    private String title;
    private String author;
    private int year;
    private int ID;
    private boolean availability;


    Book(String title, String author, int year){
        this.title = title;
        this.author = author;
        this.year = year;
        availability = true;
        ID = bookRepository.getNextId();
    }
}
