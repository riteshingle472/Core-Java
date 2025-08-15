package OOPs.College;

import java.util.Scanner;

public class Admission {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        CollegeInJava c = new CollegeInJava();
       // c.display();

        System.out.print("Enter the college Name : ");
        c.setclgName(new StringBuilder(sc.nextLine()));

        System.out.print("Enter the course : ");
        c.setcourse(new StringBuilder(sc.nextLine()));

        System.out.print("Enter the Duration : ");
        c.setduration(sc.nextDouble());

        System.out.print("Enter the Fees : ");
        c.setfees(sc.nextDouble());

        System.out.println("Printing College Details Using Getter and Setters \n");
        System.out.println("College Name : "+c.getclgName());
        System.out.println("Course : "+c.getcourse());
        System.out.println("Duration : "+c.getduration());
        System.out.println("Fees : "+c.getfees());

        System.out.println();

        System.out.print("\nEnter the college Name : ");
        sc.nextLine();
        StringBuilder clgName = new StringBuilder(sc.nextLine());

        System.out.print("Enter the Course : ");
        StringBuilder course = new StringBuilder(sc.nextLine());

        System.out.print("Enter the Duration : ");
        double duration = sc.nextDouble();

        System.out.print("Enter the Fees : ");
        double fees = sc.nextDouble();

        System.out.println();
        
        CollegeInJava c1 = new CollegeInJava(clgName,  course,  duration, fees);
        c1.display();
    }
}
