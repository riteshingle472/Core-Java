package Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Array2d {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[5];
        arr[0] = 30;
        arr[1] = 10;
        arr[2] = 20;
        arr[3] = 50;
        arr[4] = 40;
       // GetArraay(arr);

        System.out.println("Original Array ");
        PrintArray(arr);

        //int[] brr = arr;  refference array getting in stack memory which point arr address in heap 
        int[] brr = arr.clone();  // geting in heap memory  seprate memory for brr
        System.out.println("Copied Array ");
        PrintArray(brr);

        brr[0] = 0;
        brr[1] = 0;

        System.out.println("First array After changing second array ");
        PrintArray(arr);

        System.out.println("After changing second array ");
        PrintArray(brr);

        System.out.println("New array by using inbuild  method Arrays.copyOf() ");
        int[] rrr = Arrays.copyOf(brr, arr.length);
        PrintArray(rrr);
        System.out.println("New array by using inbuild  method Arrays.copyOfRange() ");
        int[] xrr = Arrays.copyOfRange(rrr, 0, arr.length);
        PrintArray(xrr);
        Arrays.sort(arr);
        PrintArray(arr);

        sc.close();
    }

    static void PrintArray(int [] arr){
        for(int i=0;i<arr.length;i++)
        System.out.print(arr[i]+" ");
        System.out.println();
    }
    static void GetArraay(int [] arr){
        Scanner sc = new Scanner(System.in);
        
        for(int i=0;i<arr.length;i++)
        arr[i] = sc.nextInt();
        System.out.println();
        sc.close();
    }
}
