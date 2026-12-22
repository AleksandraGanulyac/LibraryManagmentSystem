package Reader;

import Book.Book;

import java.util.ArrayList;
import java.util.List;

public class Reader {
    private ReaderRepository readerRepository;
    private String name;
    private int ID;
    List<Book> readerBooks = new ArrayList<>();

    Reader(String name){
        this.name = name;
        ID = readerRepository.getNextId();
    }
}
