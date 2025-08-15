package OOPs.InterfaceJava;

public class InterFrace {
    public static void main(String[] args) {
        System.out.println(A.num);
        System.out.println();

        B obj = new B();
        obj.show();
        obj.A();
    }
}

interface A {
    int num = 10;
    void show();
}
interface C{
    void A();
}

class B implements A{
    public void show(){
        System.out.println("In Show");
    }
    public void A(){
        System.out.println("In A");
    }
}
