package Sunday;

import java.util.LinkedHashMap;
import java.util.Scanner;

public class S1A7 {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter string : ");
        String s=sc.nextLine();

        LinkedHashMap<Character,Integer> map=new LinkedHashMap<>();

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        for(char ch:map.keySet()){
            System.out.print(ch+"="+map.get(ch)+" ");
        }
    }
}
