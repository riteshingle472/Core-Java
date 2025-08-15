package OOPs;

public class InnerClass {
    public static void main(String[] args) {
        A obj = new A();
        A.B obj1 = obj.new B();

        C c = new C();
        C.D obj2 = new C.D();

        obj.Abc();
        obj1.B();
        c.Abc();
        obj2.B();
    }

}

class A{
    void Abc(){
        System.out.println("Yahoo");
    }
    class B{
        void B(){
            System.out.println("Hello");
        }
    }
}
class C{
    void Abc(){
        System.out.println("Yahoo");
    }
    static class D{
        void B(){
            System.out.println("Hello");
        }
    }
}