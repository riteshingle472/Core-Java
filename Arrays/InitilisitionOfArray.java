package Arrays;

import java.util.Scanner;

public class InitilisitionOfArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] x = {1,2,3,4,5};
        System.out.println(x[3]);

        int[] arr ={1,2,36,43,56,5,67};
        int n = arr.length;

        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        sc.close();
        
    }
}
