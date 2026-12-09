package D3;

import java.util.Scanner;

public class T7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n value : ");
        int n=sc.nextInt();
        int[] arr1=new int[n];
       
        System.out.println("Enter array elements : ");
        for(int i=0;i<n;i++){
            arr1[i]=sc.nextInt();
        }

        //Brust froce TC-O(n) SC-O(n)

        /*
        int[] arr2=new int[n];
        int j=0;
        for(int i=0;i<n;i++){
            if(arr1[i]!=0){
                arr2[j]=arr1[i];
                j++;
            }
        }
        for(int i=0;i<n;i++){
            System.out.print(arr2[i]+" ");
        } */

        //Optimized TC-O(n)  SC-O(n)
        int j=0;
        for(int i=0;i<n;i++){
            if(arr1[i]!=0){
                int temp=arr1[i];
                arr1[i]=arr1[j];
                arr1[j]=temp;
                j++;
            }
        }
        for(int i=0;i<n;i++){
            System.out.print(arr1[i]+" ");
        }
    }
}
