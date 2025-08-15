package Strings;

import java.util.*;
public class PalindromeCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string : ");
        String s = sc.nextLine();
        int count = 0;

        for(int i=0;i<s.length();i++){
            for(int j=i+1;j<s.length()+1;j++){
                if(isPalindrome(s.substring(i, j)) == true){// true mean palindrome 
                    System.out.println(s.substring(i,j));
                    count ++;
                }
            }
        }

        System.out.println(count);
        sc.close();
    }

    public static boolean isPalindrome(String s){
        int i = 0 , j = s.length()-1;
        while(i<j){
            if(s.charAt(i++) != s.charAt(j--)){
                return false;
            }
        }
        return true; // false mean not a palindrome
    }
    
}
