package Arrays;

import java.util.Scanner;

public class ReversingArrray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array ");
        int n =sc.nextInt();
        System.out.println("Enter the "+n+" intiger element in array ");
        int[]arr = new int[n];

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        rev(arr);

        sc.close();
    }

    public static void rev (int[]arr ){
        int n = arr.length;

//        int j = n-1;
  //      int i = 0;

       /* while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }

        for(int k=0;k<n;k++){
            System.out.print(arr[k]+" ");;
        }*/
        int i=0 , j = n-1;

        while(j>0){
            arr[i++] = arr[j--];
        }

        for(int k=0;k<n;k++){
            System.out.print(arr[k]+" ");;
        }

        return ;

    }
}
