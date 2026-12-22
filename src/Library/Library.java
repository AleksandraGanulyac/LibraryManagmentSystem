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
        while (!validAuthor) {
            try {
                author = scanner.nextLine();
                validAuthor = true;

            } catch (InputMismatchException e) {
                System.out.println("Введите строку");
            }
        }

        boolean validYear = false;
        System.out.println("Введите год написания книги");
        while (!validYear) {
            try {
                year = scanner.nextInt();
                validYear = true;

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
    public Book findBook(){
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

        return bookRepository.getBook(ID);
    }

    //Найти книгу по названию
    public Book findTitleBook(){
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

        return bookRepository.getBook(title);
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
            bookRepository.getBook(bookID).setAvailability(false);
            return;
        }
        else{
            System.out.println("Добавление не удалось");
            return;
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
        return;
    }


    public void bookManagment(){
        System.out.println("1. Добавить книгу");
        System.out.println("2. Удалить книгу");
        System.out.println("3. Найти книгу");
        System.out.println("4. Показать все книги");
        System.out.println("5. Показать доступные книги");
        System.out.println("0. Назад");
        System.out.println("Выберите действие: ");
        int choice = 0;
        boolean valid = false;
        while (!valid) {
            try {
                choice = scanner.nextInt();
                valid = true;
            } catch (InputMismatchException e) {
                System.out.println("Введите цифру");
                scanner.nextLine();
            }
        }
        switch (choice){
            case 1:
                addBook();
                break;
            case 2:
                removeBook();
                break;
            case 3:
                findBook();
                break;
            case 4:
                displayBook();
                break;
            case 5:
                displayIsAvailability();
                break;
            case 0:
                break;
        }
        }


    }

