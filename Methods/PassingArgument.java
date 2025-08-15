package Methods;

import java.util.Scanner;

public class PassingArgument {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        intro("Ritesh",18);
        sc.close();
    }
    public static void fum(int a,int b){
        System.out.println("The sum is "+(a+b));
    }
    public static void sum(int a , int b){
        System.out.println(a+b);
    }
    public static void intro(String str ,int age){
        System.out.println("Ram Bhai "+str+" thari umra "+age);
    }
}
