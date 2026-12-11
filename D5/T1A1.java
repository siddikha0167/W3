package D5;

import java.util.Arrays;
import java.util.HashMap;

public class T1A1 {
    public static void main(String[] args) {
        int[] arr={50,10,40,50,30};
        int[] temp=arr.clone();
        Arrays.sort(temp);
        HashMap<Integer,Integer> map=new HashMap<>();
        int rank=1;
        for(int i=0;i<arr.length;i++){
            
            if(!map.containsKey(temp[i])){
                map.put(temp[i], rank++);
            }
        }
        for(int i=0;i<arr.length;i++){
            arr[i]=map.get(arr[i]);
        }
        System.out.println(Arrays.toString(arr));
    }
}
