package TwoDimentionalArray;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

public class SwapArrayList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of list : ");
        int n = sc.nextInt();
        ArrayList<Integer>arr = new ArrayList<Integer>(n);

        for(int i=0;i<n;i++){
            arr.add(sc.nextInt());
        }

       // revList(arr);

        Collections.reverse(arr);
        System.out.println(arr);

        Collections.sort(arr);
        System.out.println(arr);

        Collections.sort(arr , Collections.reverseOrder());
        System.out.println(arr);


        sc.close();


    }

    public static void revList(ArrayList<Integer>list){

        int i = 0,j = list.size()-1;

        while(i<j){
            Integer temp = list.get(i);
            list.set(i, list.get(j));
            list.set(j, temp);
            i++;
            j--;
        }
    }
}
