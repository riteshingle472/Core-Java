package OOPs;

public class Abstraction {
    public static void main(String[] args) {
        person r = new ritesh();
        r.sleep();
        r.wakeup();
    }
}

abstract class person{
    abstract void sleep();
    abstract void wakeup();
}

class ritesh extends person{
    void sleep(){
        System.out.println("Ritesh Soo Raha Hai");
        System.out.println("Kal anna");
        System.out.println("------------------------------------------------------");
    }
    
    void wakeup(){
        System.out.println("Ritesh Uth Gaya Hai ");
        System.out.println("Thodi Derr Se Anna ");
    }
}