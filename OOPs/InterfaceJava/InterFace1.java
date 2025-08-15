package OOPs.InterfaceJava;

public class InterFace1 {
    public static void main(String[] args) {
        Ritesh a = new Ritesh();
        krishna b = new krishna();
        disp D = new disp();
        D.disp(a);
        System.out.println("---------------------------------------------------");
        D.disp(b);
    }
}

interface person{
     void eat();
     void sleep();
}

class Ritesh implements person{
    public void eat(){
        System.out.println("Ritesh Eat 2x then other ");
    }
    public void sleep(){
        System.out.println("Dupahar ko sota hai or raat ko jagta hai");
    }
}

class krishna implements person{
    public void eat(){
        System.out.println("krishna eating a food ");
    }
    public void sleep(){
        System.out.println("krishna sleeping peace fully");
    }
}

class disp{
    void disp(person p){
        p.eat();
        p.sleep();
    }
}