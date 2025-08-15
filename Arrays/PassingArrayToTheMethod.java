package Arrays;

import java.util.Scanner;

public class PassingArrayToTheMethod {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[2];

        System.out.println("Enter the two number int the array ");

        for(int i=0;i<2;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Before calling change methord ...");
        for(int i=0;i<2;i++){
            System.out.print(arr[i]+" ");
        }

        change(arr);

        for(int i=0;i<2;i++){
            System.out.print(arr[i]+" ");
        }

        System.out.println();

        sc.close();

    }
    public static void change(int[]crr){
        Scanner sc = new Scanner(System.in);

        System.out.println();
        System.out.println("Change Array : ");

        crr[0] = sc.nextInt();
        crr[1] = sc.nextInt();
        sc.close();
    }
}
