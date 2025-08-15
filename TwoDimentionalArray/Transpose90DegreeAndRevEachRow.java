package TwoDimentionalArray;

import java.util.Scanner;

public class Transpose90DegreeAndRevEachRow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of row and collumn : ");
        int n = sc.nextInt();

        System.out.println("Enter "+n*n+" element : ");
        int[][] arr = new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        transpose(arr,n);
        System.out.println("After transpose Array ");
        printArray(arr, n);
        reverse(arr,n);
        System.out.println("After rotating each row ");
        printArray(arr, n);

        sc.close();
    }

    public static void transpose(int[][] arr,int n){

        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
    }

    public static void reverse(int[][] arr,int n){
        
        int i=0 , j=n-1;

        for(int k=0;k<n;k++){
            while(i<j){
                int temp = arr[k][i];
                arr[k][i]= arr[k][j];
                arr[k][j] = temp;
                i++;
                j--;
            }
        }
    }

    public static void printArray(int[][] arr,int n){

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
