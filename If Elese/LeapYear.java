import java.util.*;
public class LeapYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any year that you want to know this year is leap year or not : ");
        int year = sc.nextInt();

        if(year!=0){
            if(year%4==0){
                System.out.println("Leap year");
            }else{
                System.out.println("Not a leap year ");
            }
        }else{
            System.out.println("Invalid Arrgument");
        }
        sc.close();
    }
}
