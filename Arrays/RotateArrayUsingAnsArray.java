package Arrays;

import java.util.Scanner;

public class RotateArrayUsingAnsArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array ");
        int n = sc.nextInt();

        System.out.println("Enter the "+n+" element in array ");
        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the K steps rotation of array ");
        int k = sc.nextInt();

        int[] ans = rotate(arr, k);

        PrintArray(ans);

        sc.close();
        

    }

    static int[] rotate(int[] arr,int k){
        int n = arr.length;
        k = k%n;
        int j=0;
        int[] ans = new int[n];

        for(int i=n-k;i<n;i++){
            ans[j++] = arr[i];
        }
        for(int i=0;i<n-k;i++){
            ans[j++] = arr[i];
        }

        return ans;
    }

    static void PrintArray(int[] arr){
        
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
