package Arrays;

import java.util.Scanner;

public class RepeatingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array  ");
        int n = sc.nextInt();
        System.out.println("Enter the "+n+" Element");
        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        System.out.println("The first repeating element is "+repeat(arr));
        
        sc.close();
    }

    public static int repeat(int[]arr){
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i] == arr[j]){
                    return arr[i];
                }
            }
        }
        return -1;
    }
}
