package Sunday;

import java.util.Scanner;

public class S1A6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         System.out.println("Enter array size : ");
        int n=sc.nextInt();
        System.out.println("Enter array elements :");
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print(arr[0]+" ");
        for(int i=0;i<n-1;i++){
            boolean dup=false;
            if(arr[i]!=arr[i+1]){
                dup=true;
                
            }
            if(dup){
                System.out.print(arr[i+1]+" ");
            }
        }
    }
}
