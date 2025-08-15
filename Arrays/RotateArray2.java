package Arrays;

import java.util.Scanner;

public class RotateArray2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the size of array : ");
        int n = sc.nextInt();

        System.out.println("Enter the "+n+" element : ");
        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        
        System.out.println("Enter the k steps rotation : ");
        int k = sc.nextInt();

        Rotate(arr , k);

        PrintArray(arr);
        sc.close();
    }

    public static int[] Rotate(int[]arr , int k ){ 
        int n = arr.length;
        k = k%n;

        swap(arr , 0 , n-k-1);
        swap(arr , n-k ,n-1);
        swap(arr , 0 , n-1);

        return arr;

    }

    public static void swap(int[]arr , int st , int end){
        while(st<end){
            int temp = arr[st];
            arr[st] = arr[end];
            arr[end] = temp;
            st++;
            end--;
        }
    }

    public static void PrintArray(int[]arr){
        int n = arr.length;
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
