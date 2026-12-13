package Sunday;


import java.util.*;

public class S1A9 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter array size : ");
        int n=sc.nextInt();

        int[] arr=new int[n];

        System.out.println("Enter array elements : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        System.out.println("Enter target : ");
        int target=sc.nextInt();

        int start=0;
        int sum=0;
        boolean found=false;

        for(int end=0;end<n;end++){
            sum+=arr[end];

            while(sum>target && start<=end){
                sum-=arr[start];
                start++;
            }

            if(sum==target){
                for(int i=start;i<=end;i++){
                    System.out.print(arr[i]+" ");
                }
                found=true;
                break;
            }
        }

        if(!found){
            System.out.println("Subarray not found");
        }
    }
}

