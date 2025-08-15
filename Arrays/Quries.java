package Arrays;

import java.util.*;

public class Quries {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.println("Enter the size of array : ");
        int n = sc.nextInt();
        System.out.println("Enter the "+n+" element of array : ");
        int[]arr = new int[n+1];

        for(int i=1;i<=n;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the l ");
        int l = sc.nextInt();
        System.out.println("Enter the r : ");
        int r = sc.nextInt();
        QuriesLR(arr,l,r);
    }

    

    static void QuriesLR(int[] arr , int l , int r){
        int n = arr.length;
        int sum = 0;
        for(int i=l;i<=r;i++){
            sum += arr[i];
        }

        System.out.println("The sum is : "+sum);
       
    }
}
