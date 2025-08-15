package Recursion;

import java.util.Scanner;

public class SumOFNaturalNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        System.out.println("Sum of all natural number : "+sumOfNaturalNumber(n));

        sc.close();
    }

    public static int sumOfNaturalNumber(int n ){
        if(n==1) return 1;
        return n + sumOfNaturalNumber(n-1);
    }
}
