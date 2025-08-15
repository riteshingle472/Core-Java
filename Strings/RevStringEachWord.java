package Strings;

import java.util.*;
public class RevStringEachWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.println("Enter the string : ");
        String str = sc.nextLine();

        String ans = StrRev(str,sc);
        System.out.println(ans);
    }

    public static String StrRev(String s,Scanner sc){

        StringBuilder str = new StringBuilder("");
        String ans = new String("");
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch != ' '){
                str.append(ch);
            }
            else{
                ans += str.reverse();
                ans += ' ';
                str.setLength(0);
            }
        }
        
        str.reverse();
        ans += str;

        return ans;
    }
}
