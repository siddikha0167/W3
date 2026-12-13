package Sunday;

import java.util.Scanner;

public class S1A4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n=sc.nextInt();
        int original=n;
        int sum=0;
        if(n>0){
            while (n>0) {
                int digit=n%10;
                sum+=(digit*digit*digit);
                n=n/10;
            }
        }else{
            System.out.println("Invalid number");
        }
        if(original==sum){
            System.out.println("Armstrong");
        }else{
            System.err.println("Not armstrong");
        }
   } 
}
