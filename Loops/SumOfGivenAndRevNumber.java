package Loops;

import java.util.Scanner;

public class SumOfGivenAndRevNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        /*int rev = 0;
        int n = sc.nextInt();
        int x = 0;
        x = n;*/

        /*int[] arr = {1,2,3,4,5,6,7,8,9};
        int res = 0;

        for(int i : arr){
            res+=i;
        }*/

        int n = sc.nextInt();
        int res = n*(n+1)/2;


        System.out.println(res);

        /*while (n!=0) {
            int lastDigit = n%10;
            rev = lastDigit;
            rev *= 10;
            n/=10;
        }
        System.out.println(rev+x);*/
        sc.close();

    }
}
