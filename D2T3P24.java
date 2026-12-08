import java.util.Scanner;

public class D2T3P24 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n=sc.nextInt();
        int largest=0;
        while (n>0) {
            int digit=n%10;
            if(digit>largest){
                largest=digit;
            }
            n=n/10;
        }
        System.out.println(largest);
    }
}
