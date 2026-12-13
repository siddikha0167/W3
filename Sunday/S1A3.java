package Sunday;

import java.util.Scanner;

public class S1A3 {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter starting ,ending values : ");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int n=a;
       
        while(n>=a && n<=b){
            int count=0;
            for(int i=1;i<=n;i++){
                if(n%i==0){
                    count++;
                }   
            }
            if(count==2){
                System.out.println(n);
            }
            n++;
        }
    }
}
