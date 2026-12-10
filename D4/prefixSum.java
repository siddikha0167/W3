package D4;

public class prefixSum {
    public static void main(String[] args) {
        int[] arr={2,4,6,8,10};
        int[] prefix=new int[arr.length];
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            prefix[i]=sum;
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(prefix[i]+" ");
        }
    }
}
