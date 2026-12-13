package D2T284;


import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookDAO dao = new BookDAO();

        ArrayList<Book> books = dao.getAllBooks();
        HashSet<String> authors = new HashSet<>();
        HashMap<Integer, Book> bookMap = new HashMap<>();

        while (true) {
            authors.clear();
            bookMap.clear();

            for (Book b : books) {
                authors.add(b.getAuthor());
                bookMap.put(b.getBookId(), b);
            }

            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Display All Books");
            System.out.println("2. Display Unique Authors");
            System.out.println("3. Search Book by ID");
            System.out.println("4. Insert New Book");
            System.out.println("5. Update Book Availability");
            System.out.println("6. Delete Book");
            System.out.println("7. Display Books by Author");
            System.out.println("8. Exit");
            System.out.println("Enter your choice:");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    for (Book b : books) {
                        b.display();
                        System.out.println("----------------");
                    }
                    break;

                case 2:
                    System.out.println("Unique Authors:");

                    for (String author : authors) {
                        System.out.println(author);
                    }
                    break;

                case 3:
                    System.out.println("Enter book ID:");
                    int id = sc.nextInt();

                    Book found = bookMap.get(id);

                    if (found != null) {
                        found.display();
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case 4:
                    System.out.println("Enter book name:");
                    String name = sc.nextLine();

                    System.out.println("Enter author:");
                    String author = sc.nextLine();

                    System.out.println("Enter category:");
                    String category = sc.nextLine();

                    System.out.println("Is book available? (true/false):");
                    boolean available = sc.nextBoolean();

                    Book newBook = new Book(name, author, category, available);

                    if (dao.insertBook(newBook)) {
                        System.out.println("Book inserted successfully.");
                        books = dao.getAllBooks();
                        System.out.println("Collections refreshed.");
                    } else {
                        System.out.println("Book insertion failed.");
                    }
                    break;

                case 5:
                    System.out.println("Enter book ID:");
                    int updateId = sc.nextInt();

                    if (!bookMap.containsKey(updateId)) {
                        System.out.println("Book not found.");
                        break;
                    }

                    System.out.println("Enter availability (true/false):");
                    boolean status = sc.nextBoolean();

                    if (dao.updateAvailability(updateId, status)) {
                        System.out.println("Availability updated successfully.");
                        bookMap.get(updateId).setAvailable(status);
                        books = dao.getAllBooks();
                        System.out.println("Collections synchronized.");
                    } else {
                        System.out.println("Update failed.");
                    }
                    break;

                case 6:
                    System.out.println("Enter book ID:");
                    int deleteId = sc.nextInt();

                    if (dao.deleteBook(deleteId)) {
                        System.out.println("Book deleted successfully.");
                        books = dao.getAllBooks();
                        System.out.println("Collections synchronized.");
                    } else {
                        System.out.println("Book not found or deletion failed.");
                    }
                    break;

                case 7:
                    System.out.println("Enter author name:");
                    String searchAuthor = sc.nextLine();

                    boolean authorFound = false;

                    for (Book b : books) {
                        if (b.getAuthor().equalsIgnoreCase(searchAuthor)) {
                            b.display();
                            System.out.println("----------------");
                            authorFound = true;
                        }
                    }

                    if (!authorFound) {
                        System.out.println("No books found for this author.");
                    }
                    break;

                case 8:
                    System.out.println("Exiting Library Management System.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
