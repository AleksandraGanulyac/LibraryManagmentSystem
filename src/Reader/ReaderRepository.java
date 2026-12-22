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

    //Добавить пользователя
    public void addReader(String name){
        readers.add(new Reader(name, this));
    }

    //найти читателя по ID
    public Reader findReader(int ID){
        for(Reader reader : readers){
            if(reader.getID() == ID){
                reader.displayReader();
                return reader;
            }
        }
        System.out.println("Пользователь не найден");
        return null;
    }

    //вывод всех пользователей
    public void allReaders(){
        for(Reader reader : readers){
            reader.displayReader();
        }
    }

    //Книги пользователя
    public void readerBook(int ID){
        for(Reader reader : readers){
            if(reader.getID() == ID){
                reader.getReaderBooks();
                return;
            }
        }
        System.out.println("Пользователь не брал книг");
    }
}
