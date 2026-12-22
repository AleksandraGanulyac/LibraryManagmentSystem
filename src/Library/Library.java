package Library;
import Book.Book;
import Book.BookRepository;
import Reader.Reader;
import Reader.ReaderRepository;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Library {
    Scanner scanner = new Scanner(System.in);
    BookRepository bookRepository = new BookRepository();
    ReaderRepository readerRepository = new ReaderRepository();
    //Основные операции библиотеки

    public void addBook() {
        String title = null;
        String author = null;
        int year = 0;

        System.out.println("Введите название книги: ");
        boolean validTitle = false;
        while (!validTitle) {
            try {
                title = scanner.nextLine();
                validTitle = true;

            } catch (InputMismatchException e) {
                System.out.println("Введите строку");
            }
        }

        boolean validAuthor = false;
        System.out.println("Введите автора книги: ");
        while (!validTitle) {
            try {
                author = scanner.nextLine();
                validTitle = true;

            } catch (InputMismatchException e) {
                System.out.println("Введите строку");
            }
        }

        boolean validYear = false;
        System.out.println("Введите год написания книги");
        while (!validYear) {
            try {
                year = scanner.nextInt();
                validTitle = true;

            } catch (InputMismatchException e) {
                System.out.println("Введите цифру");
                scanner.nextLine();
            }
        }

        bookRepository.addBook(title, author, year);
    }

    //Удалить книгу
    public void removeBook() {
        int ID = 1;
        boolean idValid = false;
        System.out.println("Введите ID книги: ");
        while (!idValid) {
            try {
                ID = scanner.nextInt();
                idValid = true;
            } catch (InputMismatchException e) {
                System.out.println("Введите цифру");
                scanner.nextLine();
            }catch (IndexOutOfBoundsException e){
                System.out.println("Такого ID не существует");
                scanner.nextLine();
            }
        }
        bookRepository.removeBook(ID);
    }

    //найти книгу по ID
    public void findBook(){
        int ID = 1;
        boolean idValid = false;
        System.out.println("Введите ID книги: ");
        while (!idValid) {
            try {
                ID = scanner.nextInt();
                idValid = true;
            } catch (InputMismatchException e) {
                System.out.println("Введите цифру");
                scanner.nextLine();
            }catch (IndexOutOfBoundsException e){
                System.out.println("Такого ID не существует");
                scanner.nextLine();
            }
        }

        bookRepository.getBook(ID);
    }

    //Найти книгу по названию
    public void findTitleBook(){
        String title = null;
        boolean idValid = false;
        System.out.println("Введите название книги: ");
        while (!idValid) {
            try {
                title = scanner.nextLine();
                idValid = true;
            } catch (InputMismatchException e) {
                System.out.println("Введите строку");
                scanner.nextLine();
            }
        }

        bookRepository.getBook(title);
    }

    //Вывод всех книг
    public void displayBook(){
        bookRepository.displayBooks();
    }

    //Вывод доступных книг
    public void displayIsAvailability(){
        bookRepository.displayIsAvailability();
    }

    //Пользователь
    //Зарегистрировать пользователя
     public void addReader(){
         String name = null;
         boolean valid = false;
         System.out.println("Введите имя пользователя: ");
         while (!valid) {
             try {
                 name = scanner.nextLine();
                 valid = true;
             } catch (InputMismatchException e) {
                 System.out.println("Введите строку");
                 scanner.nextLine();
             }
         }
         readerRepository.addReader(name);
     }

     //Найти читателя по ID
     public void findReader(){
         int ID = 1;
         boolean idValid = false;
         System.out.println("Введите ID пользователя: ");
         while (!idValid) {
             try {
                 ID = scanner.nextInt();
                 idValid = true;
             } catch (InputMismatchException e) {
                 System.out.println("Введите цифру");
                 scanner.nextLine();
             }catch (IndexOutOfBoundsException e){
                 System.out.println("Такого ID не существует");
                 scanner.nextLine();
             }
         }

         readerRepository.findReader(ID);
     }

     //Посмотреть всех пользователей
     public void displayReader(){
        readerRepository.allReaders();
     }

     //Посмотреть какие книги у пользователя
     public void getUserBook(){
         int ID = 1;
         boolean idValid = false;
         System.out.println("Введите ID пользователя: ");
         while (!idValid) {
             try {
                 ID = scanner.nextInt();
                 idValid = true;
             } catch (InputMismatchException e) {
                 System.out.println("Введите цифру");
                 scanner.nextLine();
             }catch (IndexOutOfBoundsException e){
                 System.out.println("Такого ID не существует");
                 scanner.nextLine();
             }
         }

         readerRepository.readerBook(ID);
     }

     //Выдача и возврат
     //Выдача
    public void issuingBook(){
        int bookID = 1;
        boolean idValid = false;
        System.out.println("Введите ID книги: ");
        while (!idValid) {
            try {
                bookID = scanner.nextInt();
                idValid = true;
            } catch (InputMismatchException e) {
                System.out.println("Введите цифру");
                scanner.nextLine();
            }catch (IndexOutOfBoundsException e){
                System.out.println("Такого ID не существует");
                scanner.nextLine();
            }
        }
        //Проверка наличия
        if(!bookRepository.getBook(bookID).isAvailability()){
            System.out.println("Книги нет в наличии");
            return;
        }

        int userID = 1;
        boolean userValid = false;
        System.out.println("Введите ID пользователя: ");
        while (!userValid) {
            try {
                userID = scanner.nextInt();
                userValid = true;
            } catch (InputMismatchException e) {
                System.out.println("Введите цифру");
                scanner.nextLine();
            }catch (IndexOutOfBoundsException e){
                System.out.println("Такого ID не существует");
                scanner.nextLine();
            }
        }

        if(readerRepository.findReader(userID).setReaderBooks(bookRepository.getBook(bookID))){
            bookRepository.getBook(bookID).setAvailability(true);
        }
        else{
            System.out.println("Добавление не удалось");
        }
    }

    //Возврат книги
    public void returnBook(){
        int userID = 1;
        boolean userValid = false;
        System.out.println("Введите ID книги: ");
        while (!userValid) {
            try {
                userID = scanner.nextInt();
                userValid = true;
            } catch (InputMismatchException e) {
                System.out.println("Введите цифру");
                scanner.nextLine();
            }catch (IndexOutOfBoundsException e){
                System.out.println("Такого ID не существует");
                scanner.nextLine();
            }
        }

        int bookID = 1;
        boolean idValid = false;
        System.out.println("Введите ID книги: ");
        while (!idValid) {
            try {
                bookID = scanner.nextInt();
                idValid = true;
            } catch (InputMismatchException e) {
                System.out.println("Введите цифру");
                scanner.nextLine();
            }catch (IndexOutOfBoundsException e){
                System.out.println("Такого ID не существует");
                scanner.nextLine();
            }
        }

        List<Book> userBook = readerRepository.findReader(userID).getReaderBooks();

        for(Book book : userBook){
            if(bookID == book.getID()){
                userBook.remove(book);
                book.setAvailability(true);
                return;
            }
        }
    }
}
