package Arrays;

import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.println("Enter the size of array : ");

        int n = sc.nextInt();
        boolean flag = false; //flag false mean element not found
        int[] arr = new int[n];

        System.out.println("Enter the array element ..");
        
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the search element from array : ");
        int search = sc.nextInt();

        for(int i=0;i<n;i++){
            if(arr[i]==search){
                flag = true; // flag true mean element found
                break;
            }
        }

        if(flag==false) System.out.println("Element not found ");
        else System.out.println("Element found");

        sc.close();

    }
}
