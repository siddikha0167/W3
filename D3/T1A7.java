package D3;

import java.util.Scanner;

public class T1A7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n value : ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        
        System.out.println("Enter array elements : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter key to found : ");
        int key=sc.nextInt();
        for(int i=0;i<n;i++){
            
            if(arr[i]==key){
               System.out.println("found");
               return ;
            }
        }
        System.out.println("Not found ");
    }
}
//TC-O(n)
//SC-O(1)