package D3;

import java.util.Scanner;

public class T1B2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n value : ");
        int n=sc.nextInt();
        int[] arr=new int[n];
       
        System.out.println("Enter array elements : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int smallest=Integer.MAX_VALUE;
        int second=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            if(arr[i]<smallest){
                second=smallest;
                smallest=arr[i];
            }else if(arr[i]>second && smallest!=second){
                second=arr[i];
            }
        }
        if(second==Integer.MIN_VALUE){
            System.out.println("Not second smallest");
        }else{
            System.out.println(second);
        }
    }
}
//TC-O(n)
//SC-O(n)