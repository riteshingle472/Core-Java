package Strings;

import java.util.Scanner;

public class BasicOfString2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // char[] str = new char[20];
        String str = sc.nextLine();
        // System.out.println(str);
        //String s = sc.next();
        // System.out.println(s);

        // System.out.println(str.charAt(3));
        // System.out.println(str.indexOf('R'));

       // System.out.println(str.compareTo(s));


      // String strr = sc.nextLine();

//        System.out.println(strr.compareTo("Rites"));

//        System.out.println(str.concat(strr));

       // str += strr;

/*        for(int i=2;i<5;i++){
            System.out.println(str.substring(i));
        }

        System.out.println(str);

*/
        for(int i=6;i>=0;i--){
            System.out.print(str.substring(i));
        }

        for(int i=0;i<str.length();i++){
            for(int j=i+1;j<6;j++){
                System.out.println(str.substring(i, j));
            }
        }

        sc.close();
    }
}
