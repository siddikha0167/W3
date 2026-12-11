package D5;

import java.util.Scanner;

public class T1A2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size : ");
        int n=sc.nextInt();
        System.out.println("Enter array elements : ");
        int[] arr=new int[n];
        int sum=0;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            if(arr[i]>0){
                sum+=arr[i];
            }
        }
        int missing=n*(n+1)/2-sum;
        System.out.println("Missing : "+missing);
    }
}
