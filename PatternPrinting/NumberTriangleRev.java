package PatternPrinting;

import java.util.Scanner;

public class NumberTriangleRev {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number : ");
        int n = sc.nextInt();
        
        for(int i=1;i<=n;i++){
            int x =1;
            for(int j=1;j<=n;j++){
                if(i+j>n) {
                    System.out.print(x+" ");
                    x++;
                }
                else{
                    System.out.print(" "+" ");
                }
            }
            System.out.println();
        }
        sc.close();
    }
}
