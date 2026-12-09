package D3;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;

public class T4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n value : ");
        int n=sc.nextInt();
        int[] arr=new int[n];
       
        System.out.println("Enter array elements : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Duplicate : ");
        /*for(int i=0;i<n;i++){
            boolean isDuplicate=false; 
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j]){
                    isDuplicate=true;
                    break;
                }
            }
            if(isDuplicate){
                System.out.println(arr[i]);
            }
        }*/


        /*Optimized-  TC-O(nlogn) SC-O(n)

        Arrays.sort(arr);
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]==arr[i+1]){
                System.out.println(arr[i]);
            }
        }*/

        //TC-O(n)average SC-O(n)
        
        HashSet<Integer> set=new HashSet<>();
        HashSet<Integer> duplicate=new HashSet<>();

        for(int i=0;i<n;i++){
            if(!set.add(arr[i])){
                if(duplicate.add(arr[i])){
                    System.out.println(arr[i]);
                }
            }
        }
    }
}
