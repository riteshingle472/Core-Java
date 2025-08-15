package Arrays;

import java.util.Scanner;

public class SortZeroAndOne2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the "+n+" elements ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        sortArray(arr);
        printArray(arr);

        sc.close();

    }

    public static void sortArray(int[] arr){
        int n = arr.length;
        int left = 0 , right = n-1;

        while(left<right){
            if(arr[left] == 1 && arr[right] == 0){
                swap(arr,left,right);
                left++;
                right--;
            }else{
                if(arr[left] == 0) left++;
                if(arr[right] == 1) right--;
            }
        }
        return;
    }

    public static void swap(int[]arr,int left,int right){
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
        return;
    }

    public static void printArray(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        return;
    }
}
