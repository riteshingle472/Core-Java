package Loops;

import java.util.Scanner;

public class RepeatativeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number ");
        int num = sc.nextInt();
        System.out.println("Enter the check number  :");
        int n = sc.nextInt();

        int remainder = 0 , count = 0;
        while (num!=0) {
            remainder = num%10;
            System.out.println(+remainder);
            if(remainder==n) count++;
            num/=10;
        }

        System.out.println("The number which is repa=eat in "+count+" time's ");

        sc.close();
    }
}
