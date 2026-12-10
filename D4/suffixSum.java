package D4;

public class suffixSum {
    public static void main(String[] args) {
        int[] arr={2,4,6,8,10};
        int[] suffix=new int[arr.length];
        int sum=0;
        for(int i=arr.length-1;i>=0;i--){
            sum+=arr[i];
            suffix[i]=sum;
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(suffix[i]+" ");
        }
    }
}
