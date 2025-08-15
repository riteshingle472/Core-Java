package Arrays;

import java.util.Scanner;

public class SquareArray {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);

        System.out.println("Enter the size of Array : ");
        int n = sc.nextInt();
        int[]arr = new int[n];
        System.out.println("Enter the "+n+" element of array");

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        int[] ans = squareArray(arr);

        
        System.out.println("Before Array : ");
        printArray(arr);
        
        rev(ans);

        System.out.println("After Array :");
        printArray(ans);

        sc.close();
    }

    public static int[] squareArray(int[]arr){
        int n = arr.length;
        int left = 0 , right = n-1;
        int[] ans = new int[n];
        int x = 0;

        while (left<=right) {
            if(Math.abs(arr[left])>Math.abs(arr[right])){
                ans[x++] = arr[left]*arr[left]; 
                left++;
            }
            else{
                ans[x++] = arr[right]*arr[right];
                right--;
            }
        }

        return ans;
    }

    public static void printArray(int[] arr){

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }

    public static void rev(int[]arr){
        int n = arr.length;
        int i = 0 , j = n-1;
        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }
}
