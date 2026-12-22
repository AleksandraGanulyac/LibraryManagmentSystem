package Book;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class BookRepository {
    private int nextId = 1;

    List<Book> books = new ArrayList<>();

    public int getNextId() {
        return nextId;
    }

    //Добавление новой книги
    public void addBook(String title, String author, int year){
        books.add(new Book(title, author, year, this));
        nextId++;
    }

    //удаление книги
    public void removeBook(int ID){
        Iterator<Book> iterator = books.iterator();
        boolean find = false;
        while(iterator.hasNext()){
            Book book = iterator.next();

            if(ID == book.getID()){
                iterator.remove();
                find = true;
                break;
            }
        }

        if(!find){
            System.out.println("Книга не найдена");
        }
    }

    //Поиск по ID
    public Book getBook(int ID){
        for(Book book : books){
            if(book.getID() == ID){
                return book;
            }
        }
        return null;
    }

    public Book getBook(String title){
        for(Book book : books){
            if(book.getTitle().equalsIgnoreCase(title)){
                return book;
            }
        }
        return null;
    }

    public void displayBooks(){
        for(Book book : books){
            book.displayBook();
        }
    }

    public void displayIsAvailability(){
        for(Book book : books){
            if(book.isAvailability()){
                book.displayBook();
            }
        }
    }
}
