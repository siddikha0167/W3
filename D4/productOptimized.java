package D4;

public class productOptimized {
    public static void main(String[] args) {
        int[] arr={1,2,3,4};
        int total=1;
        
        for(int i=0;i<arr.length;i++){
            total*=arr[i];
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(total/arr[i]+" ");
        }
    }
}
