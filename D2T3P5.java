
import java.util.Scanner;

public class D2T3P5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n=sc.nextInt();
        int i=1;
        int sum=0;
        while (i<=n) {
            sum+=i;
            i++;
        }System.out.println("Sum of n numbers : "+sum);
    }
}
