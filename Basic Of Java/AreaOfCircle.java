import java.util.*;
public class AreaOfCircle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        double pi = 3.1415;
        double radius = sc.nextDouble();

        double AreaOfCircle = pi *radius*radius;
        System.out.println(AreaOfCircle);
        sc.close();
    }
}
