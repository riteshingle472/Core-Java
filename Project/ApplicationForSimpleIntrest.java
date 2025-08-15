package Project;

import java.util.Scanner;

class SimpleIntrest{
    long principalAmmount;
    double time;
    double si;
    static double rateOfIntrest;

    static{
        rateOfIntrest = 4.5;
    }

    void input(){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Ammount : ");
        principalAmmount = sc.nextLong();

        System.out.println();

        System.out.print("Enter the Time duration : ");
        time = sc.nextDouble();

        System.out.println();
        sc.close();
    }

    void calculate(){
        si = (principalAmmount*rateOfIntrest*time)/100;
        System.out.println("Your Simple Intrest : "+si);
        System.out.println("\nTotal Net Ammount "+(si+principalAmmount));
    }
    
}

public class ApplicationForSimpleIntrest {
    public static void main(String[] args) {

        SimpleIntrest A1 = new SimpleIntrest();

        A1.input();
        A1.calculate();
        
    }
}
