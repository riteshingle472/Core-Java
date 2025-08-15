package Arrays;

import java.util.*;

public class PrifixEqualToSufix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of Array : ");
        int n = sc.nextInt();
        System.out.println("Enter the "+n+" Element");
        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Prifix And Sufix Partition  "+PrifixSufix(arr));
    }

    public static boolean PrifixSufix(int[] arr){
        int n = arr.length;
        int totalSum = TotalSumArray(arr);
        int sufix = 0;
        int prifix = 0 ;

        for(int i=0;i<n;i++){
            prifix += arr[i];
            sufix = totalSum - prifix;
            if(prifix == sufix){
                return true;
            }
        }
        return false;
    }

    public static int TotalSumArray(int[]arr){
        int n = arr.length;
        int sum = 0;
        for(int i=0;i<n;i++){
            sum += arr[i];
        }

        return sum;
    }
}
