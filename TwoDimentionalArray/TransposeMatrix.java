package TwoDimentionalArray;

import java.util.Scanner;

public class TransposeMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of row : ");
        int r = sc.nextInt();
        System.out.println("Enter the number of column : ");
        int c = sc.nextInt();

        System.out.println("Enter the "+r*c+" elements");
        int[][] arr = new int[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        
        int[][] ans = transpose(arr,r,c);
        System.out.println("After Transpose ");
        printArray(ans,c,r);
        System.out.println("Transpose In Place");
        transposeInPlace(arr, r, c);

        sc.close(); 
    }

    static int[][] transpose(int[][] arr,int r,int c){

        int[][] a = new int[c][r];

        for(int i=0;i<c;i++){
            for(int j=0;j<r;j++){
                a[i][j] = arr[j][i];
            }
        }

        return a;
    }

    public static void printArray(int[][]arr,int r,int c){
        if(r!=c){
            System.out.println("Only for square matrix !");
            return;
        }
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void transposeInPlace(int[][] arr,int r,int c){

        if(r!=c){
            System.out.println("Only for Square Matrix !");
            return;
        }
        
        for(int i=0;i<r;i++){
            for(int j=i;j<c;j++){
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }

        printArray(arr, r, c);
    }
}
