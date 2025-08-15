package Arrays;

import java.util.Scanner;

public class OddandEvenSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array : ");
        int n = sc.nextInt();
        System.out.println("Enter the "+n+" element : ");
        int[]arr = new int[n];

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        sort(arr);
        printArray(arr);

        sc.close();

    }
    public static void sort(int[] arr){
        int n = arr.length;

        int i = 0 , j = n-1;

        while(i<j){
           /*  if(arr[i] % 2 == 0) i++;
            else {
                if(arr[j] %2 ==0){
                    int temp =arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                    j--;
                }else{
                    j--;
                }
            }*/

            if(arr[i] % 2 != 0 && arr[j] % 2 == 0){
                swap(arr ,i,j);
                i++;
                j--;
            }
            else{
                if(arr[i] % 2 == 0) i++;
                if(arr[j] % 2 != 0) j--;
            }
        }
    }

    public static void swap(int[] arr , int i , int j ){

        int temp = arr[i];
        arr[i] = arr[j] ; 
        arr[j] = temp;
    }
    public static void printArray(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        return;
    }
}
