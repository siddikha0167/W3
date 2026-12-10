package D4;
//prefix Sum  --optimized
public class rangeQuery {
    public static void main(String[] args) {
        int[] arr={2,4,6,8,10};
        int sum=0;
        int[] res=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            res[i]=sum;
        }
        //System.out.println((res[r+l]-res[r-l])); --works for only one
        int l=0;
        int r=3;
        int qsum;
        if(l==0){
            qsum=res[r];
        }else{
            qsum=res[r]-res[l-1];
        }
        System.out.println(qsum);
    }
    
}
