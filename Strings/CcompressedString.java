package Strings;

import java.util.Scanner;

public class CcompressedString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the string : ");
        String s = sc.nextLine();
        String ans = "" + s.charAt(0);
        int count = 1;
        for(int i=1;i<s.length();i++){
            char ch = s.charAt(i);
            char pastCh = s.charAt(i-1);
            if(ch == pastCh){
                count ++;
            }else if(ch == ' '){
                continue;
            }else{
                ans += count;
                count = 1;
                ans += ch;
            }
        }
        ans += count;
        System.out.println(ans);
        sc.close();
    }
}
