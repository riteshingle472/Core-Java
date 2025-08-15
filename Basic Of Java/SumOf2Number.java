import java.util.*;
public class SumOf2Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = 10 , x = 10  ;
        System.out.println(x+n);

        System.out.print("Enter a first number : ");
        int a = sc.nextInt();
        System.out.print("Enter a second number : ");
        int b = sc.nextInt();

        System.out.println(a+b);
        System.out.println("the sum of given number is  "+(a+b));
        sc.close();
    }
}
