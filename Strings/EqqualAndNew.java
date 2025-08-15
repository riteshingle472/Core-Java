package Strings;

import java.util.Scanner;

public class EqqualAndNew {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s1 = "Hello";
        String s2 = "Hello";

        String s3 = new String("hello");

        System.out.println(s1 == s2);
        System.out.println(s3.equals(s1));
        sc.close();
    }
}
