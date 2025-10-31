package ir.teaching.olia;
//******************************************************************
//******************************************************************
//*****************            BOOK CLASS          *****************
//******************************************************************
//******************************************************************

import java.util.Scanner;

public class BookStoreApp {
    public static void main(String[] args) {
        System.out.println("****************************************************");
        System.out.println("*             Book Store Application               *");
        System.out.println("****************************************************");
        System.out.println();
        //
        Scanner scanner = new Scanner(System.in);
        int defaultBookCountInBookStoreArray = 20;
        BookStore bookStore = new BookStore(defaultBookCountInBookStoreArray);
        //int booksCount = 0;
        boolean running = true;
        //
        // Show Menu
        //
        while (running) {
            System.out.println("\n\n----------------         Menu         ----------------\n\n");
            System.out.println("Press 1    to add new book");
            System.out.println("Press 2    to sell book");
            System.out.println("Press 3    to search a book by title");
            System.out.println("Press 4    to show all books info");
            System.out.println("Press 5    to show total price");
            System.out.println("Press 6    to save a book");
            System.out.println("Press 7    to quit");
            System.out.println("Enter your choice: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":  //Add new book
                    System.out.println("\n<---- Add new book ---->");
                    System.out.println("Enter title: ");
                    String title = scanner.nextLine();
                    System.out.println("Enter author: ");
                    String author = scanner.nextLine();
                    System.out.println("Enter price: ");
                    double price = 0;
                    try {
                        price = Double.parseDouble(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid price entered!");
                        continue;
                    }
                    System.out.println("Enter the number of books: ");
                    int quantity = 0;
                    try {
                        quantity = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid quantity entered!");
                        continue;
                    }
                    bookStore.addBook(new Book(title, author, price, quantity));
                    //booksCount++;
                    break;
                //
                case "2":  //Sell book
                    System.out.println("\n<---- Selling books ---->");
                    System.out.println("Enter title: ");
                    String sellTitle = scanner.nextLine();
                    System.out.println("Enter number of book for sale: ");
                    int sellQuantity = Integer.parseInt(scanner.nextLine());
                    bookStore.sellBook(sellTitle, sellQuantity);
                    break;
                //
                case "3":  //Search a book by title
                    System.out.println("\n<---- Book searching ---->");
                    System.out.println("Enter title: ");
                    String searchTitle = scanner.nextLine();
                    Book foundBook = bookStore.searchByTitle(searchTitle);
                    if (foundBook != null) {
                        System.out.println("Found book: ");
                        foundBook.printDetails();
                    }
                    else {
                        System.out.println("Book not found!");
                    }
                    break;
                case "4":  //Show all books info
                    bookStore.showAllBooks();
                    break;
                case "5":  //Show total price
                    System.out.println("Total price: ");
                    System.out.println(bookStore.calculateTotalPrice());
                    break;
                case "6":  //Save a book
                    System.out.println("\n<---- Saving book ---->");
                    System.out.println("Enter title: ");
                    String saveTitle = scanner.nextLine();
                    System.out.println("Enter number of book for save: ");
                    int saveQuantity = Integer.parseInt(scanner.nextLine());
                    bookStore.increasingBookInventory(saveTitle, saveQuantity);
                    break;
                case "7":  //Quit
                    running = false;
                    System.out.println("Good Bye!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
        scanner.close();
    }
}
