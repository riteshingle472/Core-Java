package OOPs;

import java.util.Scanner;

class Student {
    Scanner sc = new Scanner(System.in);
    int roll = sc.nextInt();
    String name = sc.next();
    String college = sc.next();
    public float per;
    public int age;
    
}

public class ex {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        Student obj = new Student();
        System.out.println(obj.name);
        System.out.println(obj.roll);
        System.out.println(obj.college);

        Student obj2 = new Student();
        System.out.println(obj2.name);
        System.out.println(obj2.roll);
        System.out.println(obj2.college);

        sc.close();

    }

}
