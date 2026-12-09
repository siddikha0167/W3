package D3;

import java.util.Scanner;

public class T1A8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n value : ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        int pc=0;
        int nc=0;
        int zc=0;
        System.out.println("Enter array elements : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            if(arr[i]>0){
                pc++;
            }else if(arr[i]<0){
                nc++;
            }else{
                zc++;
            }
        }
        System.out.println("Positive count  : "+pc);
        System.out.println("Negative count :"+nc);
        System.out.println("Zero count : "+zc);
    }    
}
//TC-O(n)
//SC-O(1)