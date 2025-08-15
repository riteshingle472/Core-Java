package Loops;

import java.util.Scanner;

public class BinaryToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the binary number : ");
        int num = sc.nextInt();

        int ans = 0,power = 0;
        while (num!=0){
            int x = num %10;
            ans += (x*Math.pow(2, power));
            num/=10;
            power ++;
        }
        System.out.println(ans);
        sc.close();

    }
}
