package Book;

public class Book {
    private BookRepository bookRepository;
    private String title;
    private String author;
    private int year;
    private int ID;
    private boolean availability;


    Book(String title, String author, int year, BookRepository bookRepository){
        this.title = title;
        this.author = author;
        this.year = year;
        this.bookRepository = bookRepository;
        availability = true;
        ID = bookRepository.getNextId();

    }

    public int getID() {
        return ID;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public boolean isAvailability() {
        return availability;
    }

    public void displayBook(){
        System.out.println("ID: " + getID() + " Автор: " + getAuthor() + " Год написания: " + getYear() + " Наличие: " + isAvailability());
    }

    public void setAvailability(boolean availability) {
        this.availability = availability;
    }
}
