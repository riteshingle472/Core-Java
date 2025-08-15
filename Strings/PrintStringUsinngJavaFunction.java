package Strings;

import java.util.Scanner;

public class PrintStringUsinngJavaFunction {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);


        System.out.println("Enter the String : ");
        String str = sc.nextLine();
        System.out.println("Enter the second string : ");
       String gtr = sc.nextLine();

       // System.out.println("Before String is : "+str);
       // System.out.println(str.compareTo(gtr));
       // str = "hello";
        
       // System.out.println("After string is : "+str);

       System.out.println(str.replace(str,gtr));
       sc.close();
    }
}
