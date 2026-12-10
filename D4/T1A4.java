package D4;

public class T1A4 {
    public static void main(String[] args) {
         
        int[] arr={2,4,6,8,10};
        int k=3;
        int sum=0;
        for(int i=arr.length-1;i>=k;i--){
            sum+=arr[i];
        }
        System.out.println(sum);
    }
    
}
