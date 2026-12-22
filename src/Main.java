import Library.Library;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {


    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Library library = new Library();
        boolean live = true;
        while(live){
            int choice = 0;
            System.out.println("БИБЛИОТЕКА");
            System.out.println("Добро пожаловать в систему управления библиотекой!");
            System.out.println("Главное меню");
            System.out.println("1. Управление книгами");
            System.out.println("2. Найти читателя по ID");
            System.out.println("3. Выдать книгу");
            System.out.println("4. Вернуть книгу");
            System.out.println("5. Просмотреть все книги");
            System.out.println("6. Просмотреть всех читателей");
            System.out.println("0. Выход");
            System.out.println("Выберите действие: ");
            boolean valid = false;
            while (!valid) {
                try {
                    choice = scanner.nextInt();
                    valid = true;
                } catch (InputMismatchException e) {
                    System.out.println("Введите цифру");
                    scanner.nextLine();
                }catch (IndexOutOfBoundsException e){
                    System.out.println("Такого ID не существует");
                    scanner.nextLine();
                }
            }

            switch (choice){
                case 1:
                    library.bookManagment();
                    break;
                case 2:
                    library.findReader();

                    break;
                case 3:
                    library.issuingBook();
                    break;
                case 4:
                    library.returnBook();
                    break;
                case 5:
                    library.displayBook();
                    break;
                case 6:
                    library.displayReader();
                    break;
                case 0:
                    live = false;
                    break;
            }
        }
    }


}
