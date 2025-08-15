package Arrays;

import java.util.Scanner;

public class Rotate2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter the "+n+" element : ");

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the position to rotate the array ");
        int pos = sc.nextInt()-1;
        System.out.println("Enter the position to end the rotation : ");
        int end = sc.nextInt()-1;
        
        rotate(arr,pos,end);

        sc.close();

    }

    public static void rotate(int[]arr,int pos,int end){
        

        while (pos<end){
            int temp = arr[pos];
            arr[pos] = arr[end];
            arr[end] = temp;
            pos++;
            end--;
        }
        



        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }

    }
}
