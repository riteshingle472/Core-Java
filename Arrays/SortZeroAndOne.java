package Arrays;

import java.util.Scanner;

public class SortZeroAndOne {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array : ");
        int n = sc.nextInt();
        System.out.println("Enter the "+n+" Element in array");
        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        sortOneAndZero(arr);
        printArray(arr);

        sc.close();

    }

    public static void sortOneAndZero(int[] arr){
        int n = arr.length;
        int count = 0;

        for(int i=0;i<n;i++){
            if(arr[i]==0){
                count ++;
            }
        }

        for(int i=0;i<n;i++){
            if(i<count) arr[i] = 0;
            else arr[i] = 1;
        }

        return ;
    }

    public static void printArray(int[]arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
