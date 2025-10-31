package ir.teaching.olia;
//******************************************************************
//******************************************************************
//*****************            BOOK CLASS          *****************
//******************************************************************
//******************************************************************

public class BookStore {
    private Book[] books;
    private int count;
    private int capacity;
    //
    public BookStore(int initialCapacity) {
        this.capacity = initialCapacity;
        this.books = new Book[capacity];
        this.count = 0;
    }
    //
    public void addBook(Book book) {
        if (count == capacity) {
            expandArray();
        }
        books[count] = book;
        count++;
    }
    //
    private void expandArray() {
        capacity *= 2;
        Book[] newBooks = new Book[capacity];
        for (int i = 0; i < count; i++) {
            newBooks[i] = books[i];
        }
        books = newBooks;
    }
    //
    public void showAllBooks() {
        System.out.println("************************************************");
        System.out.println("*     List of books available in the store     *");
        System.out.println("************************************************");
        if (count == 0) {
            System.out.println("No books are registered in the system.");
            return;
        }
        for(int i = 0; i < count; i++) {
            books[i].printDetails();
        }
    }
    //
    public Book searchByTitle(String title){
        for(int i = 0; i < count; i++) {
            if (books[i].getTitle().equalsIgnoreCase(title)) {
                return books[i];
            }
        }
        return null;
    }
    //
    public void sellBook(String title, int quantity) {
        Book book = searchByTitle(title);
        if (book == null) {
            System.out.println("Book not found.");
        } else {
            if (book.SellBook(quantity)) {
                System.out.println("The book was successfully sold.");
            }
        }
    }
    //
    public void increasingBookInventory(String title, int quantity) {
        Book book = searchByTitle(title);
        if (book == null) {
            System.out.println("Book not found.");
        } else {
            book.addInventory(quantity);
            System.out.println("Book inventory increase was successful.");
        }
    }
    //
    public double calculateTotalPrice() {
        double total = 0;
        for(int i = 0; i < count; i++) {
            if (books[i] != null) {
                total += books[i].getPrice();
            }
        }
        return total;
    }
}
