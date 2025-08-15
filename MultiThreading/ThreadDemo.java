package MultiThreading;

import java.util.*;

public class ThreadDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        System.out.println("The Calculation stared ");
        System.out.print("Enter the 1st number : ");
        int n1 = sc.nextInt();
        System.out.print("Enter the 2nd number :");
        int n2 = sc.nextInt();

        int res = n1+n2;
        System.out.println("The result is "+res);

        System.out.println("Pattern ");

        for(int i=0;i<10;i++){
            System.out.println("*****");
        }

        System.out.println("The End pattern ");

        System.out.println("Focus on your goals");
        
        for(int i=0;i<10;i++){
            System.out.println("Goals pe hi hag diya ");
        }

        System.out.println("MultiThreading nhi hai ");
        System.out.println("Only Single thread ");
//      System.out.println("Chutiya banaya tumko");

        sc.close();
    }
}
