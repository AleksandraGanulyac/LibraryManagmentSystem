package Reader;

import Book.Book;

import java.util.ArrayList;
import java.util.List;

public class ReaderRepository {
    private int nextId = 1;

    List<Book> readers = new ArrayList<>();

    public int getNextId() {
        return nextId;
    }
}
