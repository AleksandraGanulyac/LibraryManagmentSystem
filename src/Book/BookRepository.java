package Book;

import java.util.ArrayList;
import java.util.List;

public class BookRepository {
    private int nextId = 1;

    List<Book> books = new ArrayList<>();

    public int getNextId() {
        return nextId;
    }

    public void addBook(String title, String author, int year){
        books.add(new Book(title, author, year));
        nextId++;
    }
}
