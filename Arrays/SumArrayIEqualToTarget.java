package Arrays;

import java.util.Scanner;

public class SumArrayIEqualToTarget {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array :");
        int n = sc.nextInt() ;
        int [] arr = new int[n];

        System.out.println("Enter the element of array : ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the target : ");
        int target = sc.nextInt();

       /*/ for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                if(arr[i]+arr[j]==target){
                    System.out.println(i+" "+j);
                    break;
                }
            }
        }*/
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int x = arr[i]+arr[j];
                if(x==target){
                    System.out.println(i+" "+j);
                }
            }
        }
        sc.close();
    }
}
