import java.util.*;
public class CalculatePercenatgeMax60 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a English number : ");
        double English = sc.nextInt();
        System.out.println("Enter hindi number : ");
        double Hindi  = sc.nextInt();
        System.out.println("Enter the Maths number : ");
        double Maths = sc.nextInt();
        System.out.print("Enter the Drawing number : ");
        double drawing  = sc.nextInt();
        
        double total = (Maths+English+Hindi+drawing);
        double res = (total /(4*60))*100;
        System.out.println(res);
        sc.close();
    }
}
