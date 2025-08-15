package Arrays;

import java.util.Scanner;

public class SwapArray {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);

        int[] arr = new int[2];
        System.out.println("Enter the array element Only 2 : ");

        for(int i=0;i<2;i++){
            arr[i] = sc.nextInt();
        }

        swap(arr);
        for(int i=0;i<2;i++){
            System.out.print(arr[i]+" ");
        }
        sc.close();
    }
    public static void swap(int [] arr){
        int temp = arr[0];
        arr[0] = arr[1];
        arr[1] = temp;
        return;
    }
    
}
