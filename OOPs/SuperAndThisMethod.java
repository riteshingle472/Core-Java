package OOPs;

import java.util.*;

public class SuperAndThisMethod {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Demo d1 = new Demo();
        d1.statiDisplay();
        Demo d2 = new Demo(new StringBuilder("JADDU"));
        d2.statiDisplay();
        Demo d3 = new Demo(new StringBuilder("Rohit"),19);
        d3.statiDisplay();

        sc.close();
    }
}

class Demo{
    int age;
    StringBuilder name ;

    Demo(){
        this(new StringBuilder("Raju"),19);
        System.out.println("Non Parameterized Constructor ...");
        age = 19;
    }

    Demo(StringBuilder name){
        this();
        System.out.println("Single Parameterized Constructor....");
        this.name = new StringBuilder(name);
    }

    Demo(StringBuilder name, int age){
        //this(new StringBuilder("Mohan"));

        System.out.println("Double parameterized Constructor....");
        this.name = name;
        this.age = age;
    }

    void statiDisplay(){
        System.out.println("Age "+age);
        System.out.println("Name "+name);
    }

}
