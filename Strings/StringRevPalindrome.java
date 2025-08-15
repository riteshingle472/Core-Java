package Strings;

import java.util.Scanner;

public class StringRevPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

       //StringBuilder sb = new StringBuilder(str);

        int i=0,j=str.length()-1;
        boolean flag = false;

        while (i<j) {

            if(str.charAt(i++) == str.charAt(j--)){
                flag = true;
            }
            
        }

        if(flag == true ){
            System.out.println("Palindrome");
        }else{
            System.out.println("Not A Palindrome");
        }

        sc.close();
    }
    
}
