package PatternPrinting;

import java.util.Scanner;

public class AlphabetPyramid {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        int n =sc.nextInt();

        for(int i=1;i<=n;i++){
            int x = 1;
            for(int j=1;j<=n-i;j++){
                System.out.print(" "+"  ");
            }
            for(int k=1;k<=2*i-1;k++){
                System.out.print((char)(x+64)+"  ");
                x++;
            }
            System.out.println();
        }
        sc.close();
    }
}
