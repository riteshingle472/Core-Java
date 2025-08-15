package Strings;

import OOPs.Employee;

public class Testing{
    public static void main(String[] args) {
       OOPs.Employee e1 = new Employee();

        e1.name = "Ritesh";
        e1.Address = "indore MP";
        e1.age = 18;
        e1.exp = "Nothing";
        e1.commission = 12.5f;
        System.out.println("Name => "+e1.name);
        System.out.println("Age => "+e1.age);
        System.out.println("Commission => "+e1.commission);
        System.out.println("Address => "+e1.Address);
    }
}