package D3;

import java.util.Scanner;

public class T10 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n value : ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        int count=0;
        int candidate=0;
        System.out.println("Enter array elements : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        //Brust froce TC-O(n^2) SC-O(n)
        /*
        int vote=(n*50)/100;
        System.out.println(vote);
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j]){
                    count++;
                }
                
            }
            if(count>vote){
                System.out.println("count : "+arr[i]);
                return;
            }
        }
       System.out.println("No candidate");
        */

       //Optimized 

       for (int i = 0; i < n; i++) {
            if (count == 0) {
                candidate = arr[i];
            }

            if (arr[i] == candidate) {
                count++;
            } else {
                count--;
            }
        }

        // Step 2: Verify candidate
        count = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] == candidate) {
                count++;
            }
        }

        if (count > n / 2) {
            System.out.println("Majority Candidate: " + candidate);
        } else {
            System.out.println("No Majority Candidate");
        }
    }
}
