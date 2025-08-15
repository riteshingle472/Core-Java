package Arrays;

import java.util.Scanner;

public class Target3 {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       
       System.out.println("Enter the size of array ");
       int n = sc.nextInt();
       System.out.println("Enter the "+n+" Elements");
       int[]arr = new int[n];

       for(int i=0;i<n;i++){
        arr[i] = sc.nextInt();
       }
       System.out.println("Enter the target number : ");
       int target = sc.nextInt();

       for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                for(int k=j+1;k<n;k++){
                    if(arr[i]+arr[j]+arr[k]==target){
                        System.out.println("["+i+","+j+","+k+"]");
                    }
                }
            }
        }

        sc.close();
    }
}
