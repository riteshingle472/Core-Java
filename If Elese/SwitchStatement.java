import java.util.Scanner;

public class SwitchStatement {

    public static void main(String[] args) {
        
         Scanner sc = new Scanner(System.in);

         String Cricketer = sc.next();

        /* switch (Cricketer) {
            case  "MSD":
                System.out.println("Father of all cricketer ");
                break;
            case "Virat":
                System.out.println("Chikoli");
                break;
            case "Rohit":
                System.out.println("VadaPav");
                break;
            default:
                System.out.println("All noobs ");
                break;
         } */

         // Method 2

         switch (Cricketer) {
            case "dhoni"-> System.out.println("Father of all cricketer ");
            case "virat"-> System.out.println("HARCB fans Chikoli");
            case "rohit"-> System.out.println("Vada pav ");
            case "hardik" -> System.out.println("Chapri");
            default-> System.out.println("Thankyou");
         }
         sc.close();
    }
}
