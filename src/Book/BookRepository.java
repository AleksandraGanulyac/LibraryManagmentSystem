package Book;

import java.util.ArrayList;
import java.util.List;

public class BookRepository {
    private int nextId = 1;

    List<Book> books = new ArrayList<>();

    public int getNextId() {
        return nextId;
    }
}
