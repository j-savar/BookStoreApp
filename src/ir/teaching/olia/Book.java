package ir.teaching.olia;
//******************************************************************
//******************************************************************
//*****************            BOOK CLASS          *****************
//******************************************************************
//******************************************************************

public class Book {
    private final String title;
    private final String author;
    private final Double price;
    private int quantity;
    //
    //************************************************************************
    public Book(String title, String author, Double price, int quantity) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.quantity = quantity;
    }
    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }
    public Double getPrice() {
        return price;
    }
    public int getQuantity() {
        return quantity;
    }
    public boolean isAvailable() {
        return quantity > 0;
    }
    //************************************************************************
    public boolean SellBook(int count) {
        if (count <= quantity) {
            quantity -= count;
            return true;
        } else  {
            System.out.println("The requested quantity is greater than the available quantity!!");
            return false;
        }
    }
    //************************************************************************
    public void addInventory(int count) {
        if (count > 0)
            quantity += count;
    }
    //************************************************************************
    public double totalValue() {
        return price * quantity;
    }
    //************************************************************************
    public void printDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("----------------------------------");
    }
}
