package Methods;

import java.util.Scanner;

public class FactorialUsingFunction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        System.out.println(Factorial(n));
        sc.close();
    }
    public static int Factorial(int n ){
        int fact = 1;
        for(int i=1;i<=n;i++){
            fact = fact * i ;
        }
        return fact;
    }
}
