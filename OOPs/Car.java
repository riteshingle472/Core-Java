package OOPs;

public class Car {

    String name;
    int topSpeed;
    int horsePower;
    private static int mileage;

    public Car(){

    }

    public Car(String name ,int topSpeed,int horsePower){
        this.name = name;
        this.topSpeed = topSpeed;
        this.horsePower = horsePower;
        mileage++;
    }

    public static int getmileage(){
        return mileage;
    }

    /*public Car(String name,int topSpeed,int hoursePower){  // constructor
        this.name = name;
        this.topSpeed = topSpeed;
        this.hoursePower = hoursePower;
    }*/
}
