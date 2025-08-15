package PatternPrinting;

import java.util.Scanner;

public class AlphabetTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number : ");
        int n =sc.nextInt();
        


        for(int i=1;i<=n;i++){
            int temp = 65;
            for(int j=1;j<=i;j++){
                System.out.print(" "+(char)temp);
                temp++;
            }
            System.out.println();
        }
        sc.close();
    }
}
