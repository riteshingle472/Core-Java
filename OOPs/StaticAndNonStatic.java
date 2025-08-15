package OOPs;

class StaticAndNonStaticJava{

    static int a;
    static int b;
    
    int c;
    int d;

    static{ //  static block Only static variable initilized
        a = 100;
        b = 200;
    }
    {       //  Non - static block non static variable initilized / java inilized block
        c = 300;
        d = 400;
        a = 500; // Static variable can be initilize in java initilized block 
                 //but non static variable can not be initilize in static block
    }

    static void statiDisplay(){
        System.out.println("Control in static block ....");
        System.out.println("Static variable a : "+a);
        System.out.println("Static variable b : "+b);
        
    }
    void nonStaticDisplay(){
        System.out.println("Control in Non - static block ....");
        System.out.println("Static variable a : "+a);
        System.out.println("Static variable b : "+b);
        System.out.println("Non - static variable c : "+c);
        System.out.println("Non - static variable d : "+d);
        
    }


}

public class StaticAndNonStatic {
    public static void main(String[] args) {
        
        System.out.println("The main method ");
        
        //StaticAndNonStaticJava demo = new StaticAndNonStaticJava();
        StaticAndNonStaticJava  demo1 = new StaticAndNonStaticJava();
        
        System.out.println();
        StaticAndNonStaticJava.statiDisplay();
        System.out.println();
        demo1.nonStaticDisplay();
        StaticAndNonStaticJava.statiDisplay();

    }
    
}
