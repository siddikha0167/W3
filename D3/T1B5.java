package D3;

import java.util.Scanner;

public class T1B5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n value : ");
        int n=sc.nextInt();
        int[] arr=new int[n];
       
        System.out.println("Enter array elements : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Unique elements ");
        for(int i=0;i<n;i++){
            boolean isDuplicate=false; 
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j]){
                    isDuplicate=true;
                    break;
                }
            }
            if(!isDuplicate){
                System.out.println(arr[i]);
            }
        }
    }   
}
//TC-O(n)
//SC-O(n)