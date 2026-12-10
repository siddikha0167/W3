package D4;

public class Equilibrim {
    public static void main(String[] args) {
        int[] arr={1,1,1,1,5,2,2};
        
        for(int i=1;i<arr.length-2;i++){
            int pivot=i;
            int leftsum=0;
            int rightsum=0;
            for(int j=0;j<pivot;j++){
                leftsum+=arr[j];
            }
            for(int j=pivot+1;j<arr.length;j++){
                rightsum+=arr[j];
            }
            if(leftsum==rightsum){
                System.out.println(pivot);
            }
        }
    }
}
