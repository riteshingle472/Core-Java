package Project;

import java.util.Scanner;

public class PolymorphismAndInheritance1 {
    public static void main(String[] args) {

        System.out.println("Program For Student Details ");
        System.out.println();
        student s = new student();
        Display D = new Display();
        
        
        D.display(s);
    }
}

class demo{
    StringBuilder name;
    StringBuilder clg;
    StringBuilder course;
    int age;
    double fees;
    double duration;

    void fillData(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Name : ");
        name = new StringBuilder(sc.nextLine());
        System.out.println("Enter the Age : ");
        age = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the College Name : ");
        clg = new StringBuilder(sc.nextLine());
        System.out.println("Enter the Course : ");
        course = new StringBuilder(sc.nextLine());
        System.out.println("Enter the Duration of course : ");
        duration = sc.nextDouble();
        System.out.println("Enter the Fees : ");
        fees = sc.nextDouble();
    }

    demo(){}

    demo(StringBuilder name, StringBuilder clg, StringBuilder course, int age, double fees, double duration ){
        this.name = name;
        this.age = age;
        this.clg = clg;
        this.course = course;
        this.duration = duration;
        this.fees = fees;
    }

    void show(){
        System.out.println("Name : "+name);
        System.out.println("Age : "+age);
        System.out.println("College : "+clg);
        System.out.println("Course : "+course);
        System.out.println("Fees : "+fees);
        System.out.println("Duration : "+duration);
        
    }
}
class clgManegment{
    
}
class student extends demo{
   void show(){
        System.out.println("-------------------------------------------------------");
       System.out.println("Student Info ");
        super.show();
   }
}

class Display{
    void display(demo ref){
        ref.fillData();
        ref.show();
    }
}