package TwoDimentionalArray;

import java.util.Scanner;

public class FillMatrixInSpiralOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number : ");
        int n = sc.nextInt();

        System.out.println("Enter the "+n*n+" elements : ");
        int[][] matrix = new int[n][n];

        fillSpiral(matrix,n,sc);
        printSpiralArray(matrix, n);
        sc.close();

    }

    public static void fillSpiral(int[][] matrix,int n,Scanner sc){
        
        int topRow = 0,leftColumn = 0,rightColumn = n-1,bottomRow = n-1;
        int totalElement = 0;
        while(totalElement != n*n){

            // topRow -> leftColumn to rightColumn 
            for(int i=leftColumn;i<=rightColumn && totalElement < n*n;i++){
                matrix[topRow][i] = sc.nextInt();
                totalElement++;
            }
            topRow++;

            // rightColumn -> topRow to bottomRow
            for(int i=topRow;i<=bottomRow && totalElement < n*n;i++){
                matrix[i][rightColumn] = sc.nextInt();
                totalElement++;
            }
            rightColumn--;

            //bottomRow -> rightColumn to leftColumn
            for(int i=rightColumn;i>=leftColumn && totalElement < n*n;i--){
               matrix[bottomRow][i] = sc.nextInt();
               totalElement++;
            }
            bottomRow--;

            // leftColumn -> bottomRow to topRow
            for(int i=bottomRow;i>=topRow && totalElement < n*n;i--){
                matrix[i][leftColumn] = sc.nextInt();
                totalElement++;
            }
            leftColumn++;
        }
    }

    public static void printSpiralArray(int[][] arr,int n ){

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(arr[i][j] <= 9)
                System.out.print(" ");
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
