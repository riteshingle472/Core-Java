package Loops;
import java.util.*;
public class AP2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number : ");
        int n = sc.nextInt();

        System.out.println("Enter the common diference : ");
       int cd = sc.nextInt();

       int Ap = 3;

        for(int i=0;i<=n;i++){
            
            
            System.out.println(Ap);
            Ap+=cd;
        }
        sc.close();
    }
    
}
