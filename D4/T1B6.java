package D4;

import java.util.Scanner;

public class T1B6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int sum = 0;
        int max = Integer.MIN_VALUE;

        for (int i = n - 1; i >= 0; i--) {
            sum += arr[i];

            if (sum > max) {
                max = sum;
            }
        }

        System.out.println("Maximum Suffix Sum: " + max);
    }
}
