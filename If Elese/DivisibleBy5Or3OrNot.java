import java.util.*;
public class DivisibleBy5Or3OrNot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number : ");
        int n = sc .nextInt();
        if(n%5==0){
            if(n%3==0){
                System.out.println("This is divisible by 5 or 3");
            }
        }else if(n%5==0){
                System.out.println("This divisible by only 5");
            
        }else if(n%3==0){
                System.out.println("This is divisibble by only 3");
        }else{
            System.out.println("The given number is not divisible by 3 or 5");
        }
        sc.close();
    }
}
