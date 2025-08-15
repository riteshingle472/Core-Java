import java.util.*;
public class CalculatePercentage {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Engish Number : ");
        double English = sc.nextInt();
        System.out.print("Enter a hindi Number : ");
        double hindi = sc.nextInt();
        System.out.print("Enter a Physics Number : ");
        double Physics = sc.nextInt();
        System.out.print("Enter a Chemistry Number : ");
        double Chemistry = sc.nextInt();
        System.out.print("Enter a Math Number : ");
        double Maths = sc.nextInt();

        double res = (Physics+Chemistry+Maths+English+hindi)/5;
        System.out.println(res);
        sc.close();
    }
}
