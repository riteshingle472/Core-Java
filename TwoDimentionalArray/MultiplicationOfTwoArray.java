package TwoDimentionalArray;

import java.util.Scanner;

public class MultiplicationOfTwoArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first Matrix row number ");
        int r1 = sc.nextInt();
        System.out.println("Enter the First Matrix column number : ");
        int c1 = sc.nextInt();
        int[][] a = new int[r1][c1];

        System.out.println("Enter the "+r1*c1+" elements ....");

        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter the second Matrix row number ");
        int r2 = sc.nextInt();
        System.out.println("Enter the second Matrix column number : ");
        int c2 = sc.nextInt();
        int[][] b = new int[r2][c2];
        System.out.println("Enter the "+r2*c2+" elements ....");

        for(int i=0;i<r2;i++){
            for(int j=0;j<c2;j++){
                b[i][j] = sc.nextInt();
            }
        }

        multiArray(a,b,r1,r2,c1,c2);

        sc.close();
    }
    public static void multiArray(int[][]a , int[][] b,int r1, int r2 , int c1, int c2){

        if (c1 != r2) {
            System.out.println("Matrix multiplication is not possible. (c1 != r2)");
            return;
        }

        int[][] mul = new int[r1][c2];

        for(int i=0;i<r1;i++){
            for(int j=0;j<c2;j++){
                for(int k=0;k<c1;k++){
                    mul[i][j] += (a[i][k]*b[k][j]);
                }
            }
        }
        System.out.println();

        System.out.println("The multiplied Array is : ");

        printArray(mul);
    }

    public static void printArray(int[][] arr){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
