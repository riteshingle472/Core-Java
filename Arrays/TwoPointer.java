package Arrays;

import java.util.Scanner;

public class TwoPointer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array ");
        int n =sc.nextInt();

        

        int[] a = new int[n];

        for(int i=0;i<n;i++){
            a[i] = sc.nextInt();
        }
         int[] b = new int[n];

        

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                int temp = a[i];
                a[i] = b[j];
                b[j] = temp;
            }
        }

        for(int i=0;i<n;i++){
            System.out.print(b[i]+" ");
        }

        // m2

        int i=0,j=n-1;

        while (i<j) {
            int temp  = a[i];
            a[i] = a[j];
            a[j] = temp;
            i++;
            j--;
        }

        for(i=0;i<n;i++){
            System.out.print(a[i]+" ");
        }
        
        sc.close();
    }
}
