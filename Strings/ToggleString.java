package Strings;

import java.util.Scanner;

public class ToggleString {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.println("Enter the String : ");
        String str = sc.nextLine();

        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            
            int ascii = (int)ch;

            if(ascii >= 97){
                ascii -= 32;
                char chh = (char)ascii;
                
            }
            else{
                char chh;
                ascii += 32;
                chh = (char)ascii;
            }
        }
        System.out.println(str);

        sc.close();
    }
}
