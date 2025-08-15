import java.util.*;
public class LargestOfThreeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a first number : ");
        int a = sc.nextInt();
        System.out.println("Enter a second number : ");
        int b = sc.nextInt();
        System.out.println("Enter the third number : ");
        int c = sc.nextInt();

        if(a>b){
            if(a>c){
                System.out.println("The largest number is = "+a);
            }
            else{
                System.out.println("The larggest number is = "+c);
            }
        }
        else {
            if(b>c){
                System.out.println("The largest number is = "+b);
            }
            else{
                System.out.println("The largest number is = "+c);
            }
        }
        sc.close();
    }
}
