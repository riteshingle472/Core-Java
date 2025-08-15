package Loops;

import java.util.Scanner;

public class DecimalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the decimal number : ");
        int num = sc.nextInt();

        int ans = 0 , power = 1;

        while (num>0) {
            int parity = num %2;
            ans += (parity*power);
            power *= 10;
            num /= 2;
        }
        System.out.println(ans);
        sc.close();
    }
}
