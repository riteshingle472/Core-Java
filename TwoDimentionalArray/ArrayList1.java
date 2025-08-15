package TwoDimentionalArray;

import java.util.Scanner;
import java.util.ArrayList;

public class ArrayList1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer>arr = new ArrayList<>();
        
        for(int i=0;i<5;i++){
            arr.add(sc.nextInt());
        }

/*        System.out.println("Adding elements using .add");
        arr.add(1,10); // Adding new element in arraylist by passing index and element
        System.out.println(arr);

        
        arr.size();// get size of Arraylist using in loop 


        System.out.println("Modify existing element in list ");
        arr.set(1, 20); // Modifying element
        System.out.println(arr);
 

        System.out.println("Removing element by passing index ");
        arr.remove(1); // removing element in given index 
        System.out.println(arr);


        System.out.println("Removing element by passing existing element");
       // arr.remove(Integer.valueOf(5)); // removing element by passing element
        System.out.println(arr.remove(Integer.valueOf(1)));
*/
        //arr.contains(arr);
        Boolean ans = arr.contains(Integer.valueOf(2));

        System.out.print(ans+" ");

       /*ArrayList a = new ArrayList<>();

        a.add("Ritesh");
        a.add(18);
        a.add(18.5);

        System.out.println(a);

*/
        sc.close();
    }
}
