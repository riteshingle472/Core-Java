import java.util.Scanner;

public class Switch2 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

         String fruits = sc.next();

         switch (fruits) {
            case "Mango"-> System.out.println("King of fruits ");
            case "Apple"-> System.out.println("Sweet red fruit ");
            case "WaterMelon"-> System.out.println("Lal hai Pura thela lal hai");
            case "Banana"-> System.out.println("Yellow and sweet fruit");
            case "Orange"-> System.out.println("Round Orange color fruit");
            case "Grapes"-> System.out.println("Small small fruits");  
            default -> System.out.println("Sorry");
         }
         sc.close();
    }
}
