import java.util.*;
public class AbsoluteValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number : ");
        int n = sc.nextInt();

        if(n>0){
            System.out.println("Absolute Value = "+n);
        }
        else{
            n = n*(-1);
            System.out.println("Absolute value = "+n);
        }
        sc.close();
    }
}
