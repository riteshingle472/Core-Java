package OOPs;

public class Annonymos {
    public static void main(String[] args) {
        Carr sc = new showCar(){
            public void driving(){ // Annonymos Class 
                System.out.println("Driving A G Class");// we can call it only one time in program 
            } // if want to call it again then create again annonymos class 
        };
        sc.attributes();
        sc.driving();
        Carr.G_Class();
    }
}

interface Carr{
    void driving();
    default void attributes(){
        System.out.println("Marcedes G - Class Falco custom edition ");
    }

    static void G_Class(){
        System.out.println("Luxurious Car");
    }
}
class showCar implements Carr{
    public void driving (){
        System.out.println("Driving A Supra ");
    }
}