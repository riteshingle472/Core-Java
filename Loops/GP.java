package Loops;
import java.util.*;
public class GP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number : ");
        int n = sc.nextInt();
        //2,4,8,12,48...
        int GP = 1 , ratio = 2;
        for(int i=1;i<=n;i++){
            System.out.println(GP);
            GP *= ratio;
        }
        sc.close();
    }
}
