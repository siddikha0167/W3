package D4;

import java.util.Scanner;

public class T1B8 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int total = 0;

        for (int i = 0; i < n; i++) {
            total += arr[i];
        }

        int prefix = 0;
        boolean found = false;

        for (int i = 0; i < n - 1; i++) {
            prefix += arr[i];

            int suffix = total - prefix;

            if (prefix == suffix) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Array can be split");
        } else {
            System.out.println("Array cannot be split");
        }
    }
}
