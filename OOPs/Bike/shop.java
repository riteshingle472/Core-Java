package OOPs.Bike;

import java.util.Scanner;

public class shop{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Bike motoBike = new Bike();

        motoBike.manufacturing();
        System.out.println("COMPANY => "+motoBike.getcompany());
        System.out.println("MODEL => "+motoBike.getmodel());
        System.out.println("BIKE CC => "+motoBike.getcc());
        System.out.println("PRICE => "+motoBike.getprice());

        System.out.println("Enter the model ");
        StringBuilder name =new StringBuilder(sc.nextLine());

        System.out.println("Enter the CC ");
        float cc = sc.nextFloat();
        
        System.out.println("Enter the price ");
        double price = sc.nextInt();
        
        Bike motoBike2 = new Bike(name,cc,price);
        System.out.println("COMPANY => "+motoBike2.getcompany());
        System.out.println("MODEL => "+motoBike2.getmodel());
        System.out.println("BIKE CC => "+motoBike2.getcc());
        System.out.println("PRICE => "+motoBike2.getprice());

        
    }
}