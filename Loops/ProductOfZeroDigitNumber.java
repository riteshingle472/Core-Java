package Loops;
import java.util.*;
public class ProductOfZeroDigitNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int product = 1;

        while(n!=0){
            int lastDigit = n%10;
            if(lastDigit!=0){
                product *= lastDigit;
            }
            n/=10;
        }
        System.out.println(product);
        sc.close();
    }
}
