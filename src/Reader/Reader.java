package Reader;

import Book.Book;

import java.util.ArrayList;
import java.util.List;

public class Reader {
    private ReaderRepository readerRepository;
    private String name;
    private int ID;
    List<Book> readerBooks = new ArrayList<>();

    Reader(String name, ReaderRepository readerRepository){
        this.name = name;
        this.readerRepository = readerRepository;
        ID = readerRepository.getNextId();

    }

    public int getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public List<Book> getReaderBooks() {
        return readerBooks;
    }

    public void displayReader(){
        System.out.println("ID: " + ID + " Имя: " +  getName() + " Книги: " + readerBooks);
    }

    public boolean setReaderBooks(Book book){
        if(readerBooks.add(book)){
            return true;
        }
        return false;
    }
}
