import java.util.Scanner;

public class D2T3P45 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter arr size : ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter array elements : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int match=arr[0];
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                if(arr[i]==arr[j]){
                    match=arr[i];
                }
            }
            
        }
        System.out.println("Matching elements are "+match);
    }    
}
