package D4;

public class productExcept {
    public static void main(String[] args) {
        int[] arr={1,2,3,4};
        int[] res=new int[arr.length];
        
        for(int i=0;i<arr.length;i++){
           int product=1;
           for(int j=0;j<arr.length;j++){
                if(i!=j){
                    product*=arr[j];
                }
           }
           res[i]=product;
        }
        for(int i=0;i<arr.length;i++){
            System.out.println(res[i]);
        }
    }
}
