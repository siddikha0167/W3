package D3;

import java.util.Scanner;

public class T1A4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n value : ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        int evencount=0;
        int oddcount=0;
        System.out.println("Enter array elements : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            if(arr[i]%2==0){
                evencount++;
            }else{
                oddcount++;
            }
        }
        System.out.println("Even count : "+evencount);
        System.out.println("Odd Count : "+oddcount);
    }
}

//TC-O(n)
//SC-O(n)
