package Sunday;


import java.util.*;

public class S1A8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter first string : ");
        String s1=sc.nextLine().toLowerCase().replaceAll("\\s","");

        System.out.println("Enter second string : ");
        String s2=sc.nextLine().toLowerCase().replaceAll("\\s","");

        char[] a=s1.toCharArray();
        char[] b=s2.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        if(Arrays.equals(a,b)){
            System.out.println("Anagram");
        }
        else{
            System.out.println("Not Anagram");
        }
    }
}
