package D3;

import java.util.Scanner;

public class T1A1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n value : ");
        int n=sc.nextInt();
        for(int i=1;i<n;i++){
            System.out.println(i);
        }
    }
}
//TC-O(n)
//SC-O(n)