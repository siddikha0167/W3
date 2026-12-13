
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class D2T9W3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<String> movies = new ArrayList<>();

        int choice;

        do {
            System.out.println("\nMovie Watchlist Management");
            System.out.println("1. Add Movie");
            System.out.println("2. Remove Watched Movie");
            System.out.println("3. Search Movie");
            System.out.println("4. Display All Movies");
            System.out.println("5. Display Movies Alphabetically");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Movie Name: ");
                    String movie = sc.nextLine();

                    if (!movies.contains(movie)) {
                        movies.add(movie);
                        System.out.println("Movie added successfully!");
                    } else {
                        System.out.println("Movie already exists!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Movie Name to Remove: ");
                    String removeMovie = sc.nextLine();

                    if (movies.remove(removeMovie)) {
                        System.out.println("Watched movie removed successfully!");
                    } else {
                        System.out.println("Movie not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Movie Name to Search: ");
                    String searchMovie = sc.nextLine();

                    if (movies.contains(searchMovie)) {
                        System.out.println("Movie found in watchlist!");
                    } else {
                        System.out.println("Movie not found!");
                    }
                    break;

                case 4:
                    System.out.println("All Movies: " + movies);
                    break;

                case 5:
                    ArrayList<String> sortedMovies = new ArrayList<>(movies);
                    Collections.sort(sortedMovies);

                    System.out.println("Movies in Alphabetical Order: " + sortedMovies);
                    break;

                case 6:
                    System.out.println("Exiting Movie Watchlist...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
