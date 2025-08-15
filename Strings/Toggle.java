package Strings;

import java.util.Scanner;

public class Toggle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string : ");
        StringBuilder str = new StringBuilder(sc.nextLine());

        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            
            if(ch == ' ') continue;
            int ascii = (int)ch;

            if(ascii >= 97 && ascii <= 122){ //Upper case
                ascii -= 32;
                char chh = (char)ascii;
                str.setCharAt(i, chh);
            }
            else{
                if(ascii>=65 && ascii<=90){
                
                    ascii += 32;
                    char chh = (char)ascii;
                    str.setCharAt(i, chh);
                }
            }

            if(ascii < 122 && ascii > 97 || ascii < 65 && ascii > 90 ){
                continue;
            }
        }
        System.out.println(str);
        sc.close();
    }
}
