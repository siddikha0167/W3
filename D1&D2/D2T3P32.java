import java.util.Scanner;

public class D2T3P32 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter arr size : ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter array elements : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int sum=0;
        int avg=0;
        for(int i=0;i<n;i++){
            sum=sum+arr[i];
            avg=sum/n;
        }
        System.out.println(avg);
    }
}
