package TwoDimentionalArray;

import java.util.Scanner;

public class AdditionOfTwoMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of row : ");
        int r = sc.nextInt();
        System.out.println("enter the number of column : ");
        int c = sc.nextInt();
        
        int[][] arr = new int[r][c];
        int[][] arr2 = new int[r][c];

        System.out.println("Enter the first "+r*c+" Array elements");
        readArray(arr,r,c,sc);
        System.out.println("Enter the second "+r*c+" Array elements ");
        readArray(arr2,r,c,sc);
        System.out.println("Before First Array...");
        printArray(arr);
        System.out.println("Before Second Array...");
        printArray(arr2);
        addArray(arr, arr2, r, c);
        
        sc.close();
    }
    public static void readArray(int[][] arr,int r,int c,Scanner sc){
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println();

    }

    public static void addArray(int[][] arr , int[][] arr2 , int r, int c){
        int[][] srr = new int[r][c];
        
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                srr[i][j] = arr[i][j]+arr2[i][j];
            }
            
        }
        System.out.println("After the Addition of Array...");
        printArray(srr);
        return;
    }

    public static void printArray(int[][]arr){
        
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();

    }
}
