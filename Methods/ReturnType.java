package Methods;

import java.util.Scanner;

public class ReturnType {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first number : ");
        int a = sc.nextInt();
        System.out.println("Enter the second number : ");
        int b = sc.nextInt();

        System.out.println(sum(a,b));
        subtraction(a,b);

        sc.close();
    }
    public static int sum(int a , int b){
        return a+b;
    }
    public static void subtraction(int a , int b){
        System.out.println((a-b)+" this the subtraction of given number ...");
    }
}
