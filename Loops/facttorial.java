package Loops;

import java.util.Scanner;

public class facttorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number : ");
        int n = sc.nextInt();

        int fact = 1;
        for(int i=1;i<=n;i++){
            fact *= i;
            System.out.println("The "+i+" is : "+fact);
        }
        System.out.println(fact);
        sc.close();
    }
}
