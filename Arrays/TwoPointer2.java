package Arrays;

import java.util.Scanner;

public class TwoPointer2 {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int [] arr = {10,9,8,7,6,5,4,3,2,1};
        int n = arr.length;
        print(arr);
        
        int i=0 , j=n-1;

        while (i<j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }

        print(arr);

        sc.close();

   }
   public static void print(int[] arr){
       Scanner sc = new Scanner(System.in);
           for(int i=0;i<arr.length;i++){
               System.out.print(arr[i]+" ");
            System.out.println();
        }
        sc.close();
   }
}
