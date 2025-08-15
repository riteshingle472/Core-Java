import java.util.*;
public class SquareOrNot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the length : ");
        int length = sc.nextInt();
        System.out.println("Enter the breath : ");
        int breath = sc.nextInt();

        int area = length*breath;
        int perimeter = 2*(length+breath);
        
        if(area==perimeter){
            System.out.println("square");
        }else System.out.println("Not a square");
        sc.close();
    }
}
