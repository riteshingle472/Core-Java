import java.util.*;
public class TwoDigitNumberOrNot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number : ");
        int n = sc.nextInt();
        
        if(n>9 && n<100){
            System.out.println("This is two digit number ...");
        }else{
            System.out.println("This is not a two digit number ...");
        }
        sc.close();
    }
}
