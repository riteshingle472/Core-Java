package TwoDimentionalArray;

import java.util.Scanner;

public class SpiralOppositeOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of row : ");
        int r = sc.nextInt();
        System.out.println("Enter the number of colummn : ");
        int c = sc.nextInt();

        System.out.println("Enter the "+r*c+" Elements : ");
        int[][] matrix = new int[r][c];

        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                matrix[i][j] = sc.nextInt();
            }
        }

        spiralOpposite(matrix,r,c);


        sc.close();

    }

    public static void spiralOpposite(int[][] matrix,int r,int c){

        int topRow = 0,leftColumn = 0,rightColumn = c-1,bottomRow = r-1,totalElement = 0;

        while(totalElement != r*c){

            for(int i=topRow;i<=bottomRow && totalElement < r*c;i++){
                System.out.print(matrix[i][leftColumn]);
                totalElement++;
            }
            leftColumn++;

            for(int i=leftColumn;i<=rightColumn && totalElement < r*c;i++){
                System.out.print(matrix[bottomRow][i]);
                totalElement++;
            }
            bottomRow--;

            for(int i=bottomRow;i>=topRow && totalElement < r*c;i--){
                System.out.print(matrix[i][rightColumn]);
                totalElement++;
            }
            rightColumn--;

            for(int i=rightColumn;i>=leftColumn && totalElement < r*c;i--){
                System.out.print(matrix[topRow][i]);
                totalElement++;
            }
            topRow++;
        }
    }

    public static void printArray(int[][] arr,int r,int c){

        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        
    }
}
