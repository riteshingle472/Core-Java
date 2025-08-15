package Strings;

import java.util.Scanner;

public class BasicOfString {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

         String a = "ritesh";
         String b = "ritesh";

        //if(a.equals(b))
        //System.out.println("hello");

        //System.out.println(a == b);

       String s = a +" @#$%^&* "+ b;
        String str = "CSK"+100+99;
        System.out.println(str);
        System.out.println(s);

        final StringBuffer sb = new StringBuffer("MS");
        sb.append(" Dhoni");
        System.out.println(sb);
        //sb = new StringBuffer("Ritesh ");
        System.out.println(sb);
        System.out.println();
        
        sc.close();
    }
}
