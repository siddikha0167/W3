import java.util.Scanner;

public class D2T3P33 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter arr size : ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter array elements : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter a number that a greater than given number : ");
        int nc=sc.nextInt();
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>nc){
                count++;
            }
        }
        System.out.println("Count : "+count);
    }
}
