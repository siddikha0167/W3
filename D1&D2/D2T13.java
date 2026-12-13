import java.util.Scanner;

public class D2T13 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size :");
        int n=sc.nextInt();
        int[] arr=new int[n];
        int largest=0;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            if(arr[i]>largest){
                largest=arr[i];
            }
        }
        System.out.println("Largest : "+largest);
    }
}
