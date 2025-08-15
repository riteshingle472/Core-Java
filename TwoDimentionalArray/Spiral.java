package TwoDimentionalArray;

import java.util.Scanner;

public class Spiral {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows : ");
        int r = sc.nextInt();
        System.out.print("Enter the number of column : ");
        int c = sc.nextInt();

        System.out.print("Enter the number of "+r*c+" elements : ");
        int[][] Matrix = new int[r][c];

        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                Matrix[i][j] = sc.nextInt();
            }
        }

        printSpiral(Matrix,r,c);

        sc.close();
    }

    public static void printSpiral(int[][] matrix,int r,int c){
       int topRow = 0,leftColumn = 0 , rightColumn = c-1,bottomRow = r-1;
        int totalElement = 0;

       while(totalElement != r*c){

        for(int i=leftColumn;i<=rightColumn && totalElement < r*c;i++){
            System.out.print(matrix[topRow][i]+" ");
            totalElement++;
        }
        topRow++;

        for(int i=topRow;i<=bottomRow && totalElement < r*c;i++){
            System.out.print(matrix[i][rightColumn]+" ");
            totalElement++;
        }
        rightColumn--;

        for(int i=rightColumn;i>=leftColumn && totalElement < r*c;i--){
            System.out.print(matrix[bottomRow][i]+" ");
            totalElement++;
        }
        bottomRow--;

        for(int i=bottomRow;i>=topRow && totalElement < r*c;i--){
            System.out.print(matrix[i][leftColumn]+" ");
            totalElement++;
        }
        leftColumn++;
       }
    }
}
