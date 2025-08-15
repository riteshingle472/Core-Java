package OOPs;

import java.util.Scanner;

public class ConstructorJava {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        Car c = new Car("BMW m4",300,100); // constructor
        System.out.println("NAME => "+c.name);
        System.out.println("HORSEPOWER => "+c.horsePower);
        System.out.println("TOP SPEED "+c.topSpeed);
        //System.out.println(Car.mileage);
       //System.out.println(c.getmileage());
       System.out.println(Car.getmileage());

        System.out.println();

        Car c1 = new Car("Scorpio", 200, 1000);
        System.out.println("NAME => "+c1.name);
        System.out.println("HORSEPOWER => "+c1.horsePower);
        System.out.println("TOP SPEED "+c1.topSpeed);
        //System.out.println(Car.mileage());

        System.out.println();

        Car c2 = new Car("TOYOTA Supra ",400,1500);
        System.out.println("NAME => "+c2.name);
        System.out.println("HORSEPOWER TOP SPEED => "+c2.topSpeed);
        System.out.println("HORSEPOWER "+c2.horsePower);
        //System.out.println(Car.mileage());

        System.out.println();

        sc.close();
    }
}
