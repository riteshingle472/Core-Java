package Arrays;

import java.util.Scanner;

public class prefixsum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the "+n+" element in array : ");

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        //System.out.println("Enter the index number you want to find prifix sum of array : ");
        //int num = sc.nextInt();

        //prifix(arr, num);
        //int[]Prefixx = prefix2(arr);
        //printArray(Prefixx);
        prifixSum(arr);
    }

    public static void prefix(int[]arr , int num){
        int n = arr.length;
        int sum = 0;
        
        for(int i=0;i<n;i++){
            sum += arr[i];
            if(i==num) break;
        }
        System.out.println("The sum of array is : "+sum);
    }

    public static int[] prefix2(int[] arr){
        int n = arr.length;
        int[]sumPrefix = new int[n];
        sumPrefix[0] = arr[0];
        for(int i=1;i<n;i++){
            sumPrefix[i] = sumPrefix[i-1] + arr[i];
        }
        return sumPrefix;
    }

    static void prifixSum(int[]arr){
        int n = arr.length;
        
        for(int i=1;i<n;i++){
            arr[i] += arr[i-1];
        }
        printArray(arr);
    }

    public static void printArray(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }

}
