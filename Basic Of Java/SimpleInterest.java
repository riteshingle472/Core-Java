import java.util.*;
public class SimpleInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the principal : ");
        int principal = sc.nextInt();
        System.out.println("Enter the time : ");
        int time = sc.nextInt();
        System.out.println("Enter the rate : ");
        int rate = sc.nextInt();

        int si = (principal*rate*time)/100;
        System.out.println(si);
        sc.close();
    }
}