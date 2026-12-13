import java.util.Scanner;

public class D2T3P23 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n=sc.nextInt();
        int product=1;
        while(n>0){
            int digit=n%10;
            product*=digit;
            n/=10;
        }
        System.out.println("Product : "+product);
    }    
}
