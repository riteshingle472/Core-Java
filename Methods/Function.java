package Methods;

import java.util.Scanner;

public class Function {

 
    public static void fun(){
        System.out.println(" hello");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        fun();
        call();

        sc.close();
    }
    public static void call () {
        System.out.println("Le re  ");
    }
}
