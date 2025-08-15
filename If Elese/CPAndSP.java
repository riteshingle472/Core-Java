import java.util.*;
public class CPAndSP {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.print("Enter the cost price : ");
        int CP = sc.nextInt();
        System.out.print("Enter the selling price : ");
        int SP = sc.nextInt();
         
        if(SP>CP){
            int temp = SP-CP;
            System.out.println("Profit   :  "+temp);
        }
        else{
            int temp = CP-SP;
            System.out.println("loss  :  "+temp);
        }
        sc.close();
    }
}
