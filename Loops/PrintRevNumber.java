package Loops;

import java.util.Scanner;

public class PrintRevNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int rev = 0;
         while(n!=0){
            int lastDigit = n%10;
            rev += lastDigit;
            rev *=10;
            n/=10;
         }
         System.out.println(rev/=10);
         sc.close();
    }
}
