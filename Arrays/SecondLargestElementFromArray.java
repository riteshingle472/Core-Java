package Arrays;

import java.util.Scanner;

public class SecondLargestElementFromArray {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        int max = Integer.MIN_VALUE;
        int lastSec =0;

        for(int i=0;i<n;i++){
            if(arr[i]>max) max = arr[i];
        }

        for(int i=0;i<n;i++){
            if(arr[i]>lastSec && arr[i]!=max ) lastSec = arr[i];
        }

        System.out.println("The maximum element of array is : "+max);
        System.out.println("The second larg element is : "+lastSec);

        sc.close();
    }
}
