package D4;

public class T1B4 {
    public static void main(String[] args) {
        int[] arr={1,3,5,2,2};
        int totalSum=0;
        int leftSum=0;
        for(int i=0;i<arr.length;i++){
            totalSum+=arr[i];
        }
        for(int i=0;i<arr.length;i++){
            int rightSum=totalSum-leftSum-arr[i];
            
            System.out.println("Index : "+i);
            System.out.println("Left sum : "+leftSum);
            System.out.println("Right sum : "+rightSum);
            
            leftSum+=arr[i];
        }
    }
}
