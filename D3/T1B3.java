package D3;

import java.util.Scanner;

public class T1B3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n value : ");
        int n=sc.nextInt();
        int[] arr=new int[n];
       
        System.out.println("Enter array elements : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter a number to check how many times repeated : ");
        int visited=sc.nextInt();
        int count=0;
        for(int i=0;i<n;i++){
            if(visited==arr[i]){
                count++;
            }
        }
        System.out.println("Count : "+count);
    }    
}
