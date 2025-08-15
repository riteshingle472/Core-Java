package Loops;

import java.util.Scanner;

public class FibonaciNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number : ");
        int n = sc.nextInt();

       // int sum = 0 ;
       /* if(n==0) System.out.println(n);
        else{
            if(n==1 || n==3) System.out.println(1);
        }*/
        int a = 0 , b = 1;

        for(int i=1;i<=n;i++){
            int temp = b;
            b = b+a;
            a = temp;
        }
        System.out.println("the fibonaci number is "+b);
        
        sc.close();
    }
}
