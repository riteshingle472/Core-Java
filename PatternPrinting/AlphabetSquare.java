package PatternPrinting;

import java.util.Scanner;

public class AlphabetSquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of row : ");
        int row = sc.nextInt();
        System.out.println(("Enter the number of column : "));
        int column = sc.nextInt();
        
        for(int i=1;i<=row;i++){
            int n = 65;
            for(int j=1;j<=column;j++){
                System.out.print((char)n);
                n++;
            }
            System.out.println();
        }
        sc.close();
    }
}
