import java.util.Scanner;

public class D2T3P41 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first arr size : ");
        int n1=sc.nextInt();
        int[] arr=new int[n1];
        System.out.println("enter array1 elements : ");
        for(int i=0;i<n1;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter second arr size : ");
        int n2=sc.nextInt();
        int[] arr2=new int[n2];
        System.out.println("enter array2 elements : ");
        for(int i=0;i<n2;i++){
            arr2[i]=sc.nextInt();
        }
        for(int i=0;i<n1;i++){
            for(int j=0;j<n2;j++){
                System.out.println(arr[i]+","+arr2[j]);
            }
        }
    }
}
