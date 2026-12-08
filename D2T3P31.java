import java.util.Scanner;

public class D2T3P31 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter arr size : ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter array elements : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
         System.out.println("Reverse of array : ");
        for(int i=arr.length-1;i>=0;i--){
           System.out.println(arr[i]);
        }
    }
}
