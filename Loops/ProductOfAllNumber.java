package Loops;

import java.util.Scanner;

public class ProductOfAllNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int product  = 1 , lastDigit = 0 ;

        while (n!=0) {
            lastDigit = n%10;
            product *= lastDigit;
            n/=10;
        }
        System.out.println(product);
        sc.close();
    }
}
