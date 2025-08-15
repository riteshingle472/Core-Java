package OOPs.InterfaceJava;

public class Java8Feature {
    public static void main(String[] args) {
        B b = new B();
        b.Dis();
        b.sleep();
        A.eat();
    }
}

interface A{
    void Dis();
    default void sleep(){
        System.out.println("Ritesh");
    }
    static void eat(){
        System.out.println("Food");
    }
}

class B implements A{
    public void Dis(){
        System.out.println("Hello ");
    }
}