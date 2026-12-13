import java.util.Scanner;

public class D2T3P35 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter arr size : ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter array elements : ");
        boolean positive=true;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            if(arr[i]<0){
                positive=false;
            }
        }
        if(positive){
            System.out.println("All elements are Positive ");
        }else{
            System.out.println("All elements are not positive ");
        }
    }
    
}
