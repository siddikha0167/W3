package D2T284;


public class Book {
    private int bookId;
    private String bookName;
    private String author;
    private String category;
    private boolean available;

    public Book() {
    }

    public Book(String bookName, String author, String category, boolean available) {
        this.bookName = bookName;
        this.author = author;
        this.category = category;
        this.available = available;
    }

    public Book(int bookId, String bookName, String author,
                String category, boolean available) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.category = category;
        this.available = available;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthor() {
        return author;
    }

    public String getCategory() {
        return category;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void display() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Category: " + category);
        System.out.println("Available: " + (available ? "Yes" : "No"));
    }
}

