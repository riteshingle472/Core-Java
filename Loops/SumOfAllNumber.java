package Loops;

import java.util.Scanner;

public class SumOfAllNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int sum = 0 , lastDigit = 0;
        
        while (n!=0) {
            lastDigit =  n%10;
            sum += lastDigit;
            n/=10;
        }
        System.out.println("The sum of all given digit is : "+sum);
        sc.close();
    }
}
