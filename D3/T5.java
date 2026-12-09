package D3;

import java.util.HashSet;
import java.util.Scanner;

public class T5 {
    public static void main(String[] args) {
        //Brute force   TC-O(n^2) SC-O(n)

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n value : ");
        int n=sc.nextInt();
        int[] arr=new int[n];
       
        System.out.println("Enter array elements : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter target value :");
        int target=sc.nextInt();
        /*for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                if(arr[i]+arr[j]==target){
                    System.out.println(arr[i]+"+"+arr[j]+"="+(arr[i]+arr[j]));
                }
            }
        }*/


        //Optimised 

        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<n;i++){
            set.add(arr[i]);
            int complement=target-arr[i];

            if(set.contains(complement)){
                System.out.println(complement+" + "+arr[i]+" = "+target);
            }     
        }
    }
}
