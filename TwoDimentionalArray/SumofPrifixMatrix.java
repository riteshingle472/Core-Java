package TwoDimentionalArray;

import java.util.Scanner;

public class SumofPrifixMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.print("Enter the number of row and column : ");
        int n = sc.nextInt();

        System.out.println("Enter the "+n*n+" elements in matrix : ");
        int[][] matrix = new int[n][n];

        

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                matrix[i][j] = sc.nextInt();
            }
        }

        

        System.out.print("Enter the l1 : ");
        int l1 = sc.nextInt();
        System.out.print("Enter the r1 : ");
        int r1 = sc.nextInt();
        System.out.print("Enter the l2 : ");
        int l2 = sc.nextInt();
        System.out.print("Enter the r2 : ");
        int r2 = sc.nextInt();

        System.out.println("Using brute force method : ");
        System.out.println("The sum is : "+sumOfRectangleMatrix(matrix,l1,l2,r1,r2));

        prifixSum(matrix);
        
        System.out.println("Without using brute force method : ");
        System.out.println("The sum is : "+sumOfRectangleMatrix2(matrix,l1,l2,r1,r2));

        System.out.println("The sum is : "+sumOfRectangleMatrix3(matrix,l1,l2,r1,r2));

        System.out.println("Printing Prifix Array ...");

        prifixSum(matrix);
        
        sc.close();
    }

    public static int sumOfRectangleMatrix(int[][] matrix,int l1,int l2,int r1,int r2){
        int sum = 0;

        for(int i=l1;i<=l2;i++){
            for(int j=r1;j<=r2;j++){
                sum += matrix[i][j];
            }
        }

        return sum;
    }

    public static int sumOfRectangleMatrix2(int[][] matrix,int l1,int l2,int r1,int r2){
        int sum = 0;

        

        for(int i=l1;i<=l2;i++){
                if(r1 >= 1)
                    sum += matrix[i][r2] - matrix[i][r1-1];
                else
                    sum += matrix[i][r2];
        }

        return sum;
    }

    public static int sumOfRectangleMatrix3(int[][] matrix,int l1,int l2,int r1,int r2){
        
        int left = 0,leftup = 0,up = 0;

        //prifixSum(matrix);
        int sum = matrix[l2][r2];

        if(l1 > 0){
            up = matrix[l1-1][r2];
         }

        if(r1 > 0){
           left = matrix[l2][r1-1];
        }
        
        if(l1 > 0 && r1 > 0){
            leftup = matrix[l1-1][r1-1];
        }

        int ans = sum-up-left+leftup;

        return ans ;
    
    }

    public static void prifixSum(int[][] matrix){
        int r = matrix.length;
        int c = matrix[0].length;

        for(int i=0;i<r;i++){
            for(int j=1;j<c;j++){
                matrix[i][j] += matrix[i][j-1];
            }
        }

        // prifix sum of column after row 

        for(int j=0;j<c;j++){
            for(int i=1;i<r;i++){
                matrix[i][j] += matrix[i-1][j];
            }
        }

    }

    public static void printArray(int[][] matrix){
        int r = matrix.length;
        int c = matrix[0].length;

        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
    }
}
