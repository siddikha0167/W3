package D3;

import java.util.Scanner;

public class T6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n value : ");
        int n=sc.nextInt();
        int[] arr=new int[n];
       
        System.out.println("Enter array elements : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        //Brute force  TC-O(n^2)  SC-O(n)
        /*
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]>arr[j]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
       System.out.println("second Highest salary : "+arr[arr.length-2]);
        */

       //Optimized   TC-O(n)  SC-O(n)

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
            System.out.println("Not second highest salary");
        }else{
            System.out.println("Second highest salary : "+second);
        }
    }
}
