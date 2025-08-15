package Arrays;

import java.util.Scanner;

public class RotateArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of Array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the Position of Array you wnat to swap : ");
        int i = sc.nextInt()-1;
        System.out.println("Enter the Position of Array Where you wnat to swap it  : ");
        int j = sc.nextInt()-1;

        while (i<j) {

            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            j--;
            i++;
            
        }
        for(int l=0;l<arr.length;l++){
            System.out.print(arr[l]+" ");
        }
      
        sc.close();
    } 
}
