package Arrays;

import java.util.*;

public class Target {

    static void GetArray(int[]arr){
       Scanner sc =new Scanner(System.in);
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println();
    }
    static void PrintArray(int[]arr){
        Scanner sc =new Scanner(System.in);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        System.out.println("Enter the size of array : ");
        int n = sc.nextInt();

        int []  arr = new int[n];
        GetArray(arr);

        int count = 0;
        //int ans ;

        System.out.println("Enter the target of array sum ");
        int target = sc.nextInt();

        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                if(arr[i] + arr[j]==target){
                    count ++;
                    System.out.println("["+i+","+j+"]");
                }
            }
        }
        System.out.println(count+" pairs are available in array ");

        sc.close();
    }
}
