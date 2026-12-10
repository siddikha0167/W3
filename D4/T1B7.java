package D4;

import java.util.Scanner;

public class T1B7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size : ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        int total = 0;
        System.out.println("Enter array elements :");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            total += arr[i];
        }

        int leftSum = 0;
        int minDiff = Integer.MAX_VALUE;
        int index = -1;

        for (int i = 0; i < n; i++) {
            int rightSum = total - leftSum - arr[i];

            int diff = Math.abs(leftSum - rightSum);

            if (diff < minDiff) {
                minDiff = diff;
                index = i;
            }

            leftSum += arr[i];
        }

        System.out.println("Minimum Difference: " + minDiff);
        System.out.println("Index: " + index);
    }
}
