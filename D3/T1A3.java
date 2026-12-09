package D3;

import java.util.Scanner;

public class T1A3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n value : ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        int sum=0;
        int avg=0;
        System.out.println("Enter array elements : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            sum=sum+arr[i];
            avg=sum/n;
        }
        System.out.println("Sum : "+sum);
        System.out.println("Average : "+avg);
    }
}
//TC-O(n)
//SC-O(1)
