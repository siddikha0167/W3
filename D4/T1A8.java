package D4;

import java.util.Scanner;

public class T1A8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] arr={2,4,6,8,10};
        int sum=0;
        int[] prefix=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            prefix[i]=sum;
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(prefix[i]+" ");
        }
        System.out.println("\nEnter a index number to update ");
        int index=sc.nextInt();
        System.out.println("Enetr a updated value : ");
        int value=sc.nextInt();
        arr[index]=value;
        int usum=0;
        int[] uprefix=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            usum+=arr[i];
            uprefix[i]=usum;
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(uprefix[i]+" ");
        }
        int l=0;
        int r=3;
        int qsum;
        if(l==0){
            qsum=uprefix[r];
        }else{
            qsum=uprefix[r]-uprefix[l-1];
        }
        System.out.println("\n"+qsum);
    }
}
