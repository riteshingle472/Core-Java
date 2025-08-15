package Methods;

import java.util.Scanner;

public class Swap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Value of A ");
        int a = sc.nextInt();
        System.out.println("Enter the value of B ");
        int b = sc.nextInt();

        System.out.println("Before swap the value of A and B");
        System.out.println("A : "+a);
        System.out.println("B : "+b);
        System.out.println();

        swap(a,b);
        SWAP(a, b);

        sc.close();


    }

    public static void swap(int a , int b){

        int temp = a;
        a = b;
        b = temp;
        System.out.println("After swap The value of A and B ");
        System.out.println("A : "+a);
        System.out.println("B : "+b);
        System.out.println();
    }

    public static void SWAP(int a,int b){
        System.out.println("Without using temp variable");

        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("A : "+a);
        System.out.println("B : "+b);
        System.out.println();
    }
}
