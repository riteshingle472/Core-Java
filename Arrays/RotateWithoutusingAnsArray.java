package Arrays;

import java.util.Scanner;

public class RotateWithoutusingAnsArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array ");
        int n = sc.nextInt();
        System.out.println("Enter the "+n+" element ");
        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the k steps to rotate array : ");
        int k = sc.nextInt();

        Rotarray(arr,k);

        PrintArray(arr);

        sc.close();

    }
    static void rev(int[]arr ,int st ,int end){
        while (st<end) {
            int temp = arr[st];
            arr[st] = arr[end];
            arr[end] = temp;
            st++;
            end--;
        }
    }

    static int[] Rotarray(int[] arr, int k){
        int n = arr.length;
        k = k%n;
        rev(arr ,0 , n-k-1);
        rev(arr, n-k , n-1);
        rev(arr, 0 , n-1);

        return arr;
    }

    static void PrintArray(int[] arr){
        
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
