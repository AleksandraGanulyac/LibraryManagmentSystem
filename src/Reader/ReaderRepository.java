package Reader;

import Book.Book;

import java.util.ArrayList;
import java.util.List;

public class ReaderRepository {
    private int nextId = 1;

    List<Reader> readers = new ArrayList<>();

    public int getNextId() {
        return nextId;
    }

    public void addReader(String name){
        readers.add(new Reader(name));
    }
}
