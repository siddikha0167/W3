package D3;

import java.util.Scanner;

public class T1B1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n value : ");
        int n=sc.nextInt();
        int[] arr=new int[n];
       
        System.out.println("Enter array elements : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int largest=Integer.MIN_VALUE;
        int second=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(arr[i]>largest){
                second=largest;
                largest=arr[i];
            }else if(arr[i]>second && largest!=second){
                second=arr[i];
            }
        }
        if(second==Integer.MIN_VALUE){
            System.out.println("Not second largest");
        }else{
            System.out.println(second);
        }
    }
}
//TC-O(n)
//SC-O(n)