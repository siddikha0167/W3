package D3;


public class T11P2 {
    public static void main(String[] args) {
        int[] arr = {100, 4, 200, 1, 3, 2, 5};

        int maxLength = 0;
        int start = 0;

        for (int i = 0; i < arr.length; i++) {
            int current = arr[i];
            int count = 1;

            while (true) {
                boolean found = false;

                for (int j = 0; j < arr.length; j++) {
                    if (arr[j] == current + 1) {
                        current++;
                        count++;
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    break;
                }
            }

            if (count > maxLength) {
                maxLength = count;
                start = arr[i];
            }
        }

        System.out.print("Longest Consecutive Sequence: ");

        for (int i = 0; i < maxLength; i++) {
            System.out.print((start + i) + " ");
        }

        System.out.println();
        System.out.println("Length: " + maxLength);
    }
}

//Optimized

/*

import java.util.HashSet;

public class T11P2 {
    public static void main(String[] args) {
        int[] arr = {100, 4, 200, 1, 3, 2, 5};

        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        int maxLength = 0;
        int start = 0;

        for (int num : set) {
            if (!set.contains(num - 1)) {
                int current = num;
                int count = 1;

                while (set.contains(current + 1)) {
                    current++;
                    count++;
                }

                if (count > maxLength) {
                    maxLength = count;
                    start = num;
                }
            }
        }

        System.out.print("Longest Consecutive Sequence: ");

        for (int i = 0; i < maxLength; i++) {
            System.out.print((start + i) + " ");
        }

        System.out.println();
        System.out.println("Length: " + maxLength);
    }
}
 */