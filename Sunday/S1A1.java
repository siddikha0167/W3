package Sunday;

import java.util.Scanner;

public class S1A1 {
   public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n=sc.nextInt();
        int reverse=0;
        if(n>0){
            while (n>0) {
                int digit=n%10;
                reverse=reverse*10+digit;
                n=n/10;
            }
        }else{
            System.out.println("Invalid number");
        }
        System.out.println("Reverse : "+reverse);
   } 
}
