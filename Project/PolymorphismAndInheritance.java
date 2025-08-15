package Project;

public class PolymorphismAndInheritance {
    public static void main(String[] args) {
        Aeroplane1 a1 = new Aeroplane1();
        //a1.fly1();
        //a1.takeOff1();

        //System.out.println("----------------------------------------------");

        Cargoplane1 cp = new Cargoplane1();
        //cp.fly1();
        //cp.takeOff1();

        //System.out.println("----------------------------------------------");
        
        PassengerPlane1 pp = new PassengerPlane1();
        //pp.fly1();
        //pp.takeOff1();

        Airpot a = new Airpot();
        a.poly(a1);
        System.out.println("----------------------------------------------");
        a.poly(cp);
        System.out.println("----------------------------------------------");
        a.poly(pp);
        
    }
}

class Airpot{
    public void poly(Aeroplane1 ref){
        ref.fly1();
        ref.takeOff1();
    }
}

class Aeroplane1{
    void fly1(){
        System.out.println("Aeroplane fly");
    }

    void takeOff1(){
        System.out.println("Aeroplane TakeOff");
    }
}

class Cargoplane1 extends Aeroplane1{
    void fly1(){
        System.out.println("Cargoplane Fly");
    }
    void takeOff1(){
        System.out.println("Cargoplane TakeOff");
    }
}

class PassengerPlane1 extends Aeroplane1{
    void fly1(){
        System.out.println("Passenger Plane Fly");
    }
    void takeOff1(){
        System.out.println("Passenger Plane TakeOff");
    }
}