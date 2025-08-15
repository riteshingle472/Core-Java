package Methods;

import java.util.Scanner;

public class IntroStudent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        intro("Ritesh Ingle","BCA",18,"Renaissance University");
        intro("Katta","Gavar",19,"Ghar");

        sc.close();
    }
    public static void intro(String name , String clas , int age , String college){
        System.out.println("Name => "+name);
        System.out.println("Class => "+clas);
        System.out.println("Age => "+age);
        System.out.println("College => "+college);
        System.out.println();
    }
}
