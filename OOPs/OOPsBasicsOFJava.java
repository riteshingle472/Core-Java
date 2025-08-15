package OOPs;

import java.util.Scanner;

public class OOPsBasicsOFJava {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Employee s = new Employee();

        s.name = sc.next();
        s.age = sc.nextInt();
        s.exp = sc.nextLine();
        sc.nextLine();
        s.commission = sc.nextFloat();
       sc.nextLine();
        s.Address = sc.nextLine();

        System.out.println("Name => "+s.name);
        System.out.println("Age => "+s.age);
        System.out.println("Commission => "+s.commission);
        System.out.println("Address => "+s.Address);

        sc.close();
        
    }


    //Creating new Data Type 
    /*public static class Emoloyee{
        String name ;
        int age;
        String exp;
        float commisition;
        String Address;
    }*/
}
