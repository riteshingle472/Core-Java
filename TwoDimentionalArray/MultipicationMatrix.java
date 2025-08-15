package TwoDimentionalArray;

import java.util.*;
public class MultipicationMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the First matrix row : ");
        int r1 = sc.nextInt();
        System.out.println("Enter the First metrix columns : ");
        int c1 = sc.nextInt();

        System.out.println("Enter the "+r1*c1+" elements : ");
        int[][] a = new int[r1][c1];

        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter the Second matrix row : ");
        int r2 = sc.nextInt();
        System.out.println("Enter the Second matrix column : ");
        int c2  = sc.nextInt();

        System.out.println("Enter the "+r2*c2+" elements : ");
        int[][] b = new int[r2][c2];

        for(int i=0;i<r2;i++){
            for(int j=0;j<c2;j++){
                b[i][j] = sc.nextInt();
            }
        }

        multiplicationArray(a,b,r1,r2,c1,c2);

        sc.close();
        
    }

    public static void multiplicationArray(int[][] a,int[][] b,int r1,int r2,int c1,int c2){

        if(c1!=r2){
            return;
        }else{

            int[][] arr = new int[r1][c2];

            for(int i=0;i<r1;i++){
                for(int j=0;j<c2;j++){
                    for(int k=0;k<c1;k++){
                        arr[i][j] += a[i][k]*b[k][j];
                    }
                }
            }

            printArray(arr,r1,c2);
        }
    }

    public static void printArray(int[][]arr,int r1,int c2){
        for(int i=0;i<r1;i++){
            for(int j=0;j<c2;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
