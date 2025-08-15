package OOPs.Inheritance;

public class Inheritance4 {
    public static void main(String[] args) {
        demo1 d1 = new demo1();
        d1.Overriding(10);
        demo d = new demo();
        d.Overriding(2);
    }
}

class demo{
    String name ;
    int age;

    int Overriding(int age){
        System.out.println("Parents Class Demo Method Overriding");
        age = 97;
        System.out.println("Age is "+age);
        return age;
    }
}

class demo1 extends demo{
    demo1(){
        System.out.println("Child Class Constructor ...");
    }
    int Overriding(int age){
        System.out.println("Child Class Demo 1 Method Overriding Has Been Overrid or modified");
        age = 29;
        System.out.println("Age is "+age);
        return age;
    }
}
