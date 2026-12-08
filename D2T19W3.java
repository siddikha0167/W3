
import java.util.*;

public class D2T19W3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TreeMap<String, Long> cities = new TreeMap<>();

        while (true) {
            System.out.println("\n1. Add City");
            System.out.println("2. Update Population");
            System.out.println("3. Display Cities");
            System.out.println("4. Find Highest Population");
            System.out.println("5. Display Cities Above 10 Lakh");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter City Name: ");
                    String city = sc.nextLine();

                    System.out.print("Enter Population: ");
                    long population = sc.nextLong();

                    cities.put(city, population);
                    System.out.println("City added successfully");
                    break;

                case 2:
                    System.out.print("Enter City Name: ");
                    String updateCity = sc.nextLine();

                    if (cities.containsKey(updateCity)) {
                        System.out.print("Enter New Population: ");
                        long newPopulation = sc.nextLong();
                        cities.put(updateCity, newPopulation);
                        System.out.println("Population updated successfully");
                    } else {
                        System.out.println("City not found");
                    }
                    break;

                case 3:
                    if (cities.isEmpty()) {
                        System.out.println("No city records found");
                    } else {
                        System.out.println("Cities in Alphabetical Order:");
                        for (Map.Entry<String, Long> entry : cities.entrySet()) {
                            System.out.println(entry.getKey() + " : " + entry.getValue());
                        }
                    }
                    break;

                case 4:
                    if (cities.isEmpty()) {
                        System.out.println("No city records found");
                    } else {
                        String highestCity = "";
                        long highestPopulation = Long.MIN_VALUE;

                        for (Map.Entry<String, Long> entry : cities.entrySet()) {
                            if (entry.getValue() > highestPopulation) {
                                highestPopulation = entry.getValue();
                                highestCity = entry.getKey();
                            }
                        }

                        System.out.println("City with Highest Population: " + highestCity);
                        System.out.println("Population: " + highestPopulation);
                    }
                    break;

                case 5:
                    boolean found = false;

                    System.out.println("Cities with Population Above 10 Lakh:");

                    for (Map.Entry<String, Long> entry : cities.entrySet()) {
                        if (entry.getValue() > 1000000) {
                            System.out.println(entry.getKey() + " : " + entry.getValue());
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No cities found");
                    }
                    break;

                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
