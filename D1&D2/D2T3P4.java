import java.util.Scanner;

public class D2T3P4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n=sc.nextInt();
        int i=1;
        while (i<=n) {
            System.out.println("first n numbers : "+i);
            i++;
        }
    }
}
