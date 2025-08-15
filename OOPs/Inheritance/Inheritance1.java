package OOPs.Inheritance;

public class Inheritance1 {
    public static void main(String[] args) {

        /*Aeroplane a = new Aeroplane();
        a.takeOff();
        a.fly();*/

        Cargoplane cp = new Cargoplane();
        cp.cargo();
        cp.fly();
        cp.takeOff();

        System.out.println();

        PassengerPlane pp = new PassengerPlane();
        pp.fly();
        pp.takeOff();;
        pp.passengerr();
        
    }
}

class Aeroplane{
    public void takeOff(){
        System.out.println("Aeroplane Taking Off");
    }
    public void fly(){
        System.out.println("Aeroplane Flies ");
    }
}
class Cargoplane extends Aeroplane{
    public void fly(){
        System.out.println("Cargoplane flies ");
    }
    public void cargo(){
        System.out.println("Cargoplane flies in height");
    }
}
class PassengerPlane extends Aeroplane{
    public void fly(){
        System.out.println("Passenger Plane flies");
    }
    public void passengerr(){
        System.out.println("Carries Passenger");
    }
}
