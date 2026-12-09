package D3;

import java.util.Scanner;

public class T1A6 {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n value : ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        int smallest=arr[0];
        System.out.println("Enter array elements : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            if(arr[i]<smallest){
                smallest=arr[i];
            }
        }
        System.out.println("Min Element  : "+smallest);
    }    
}
//TC-O(n)
//SC-O(1)