package Collection;

import java.util.*;
public class ArrayListCollection {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList al1 = new ArrayList();
        al1.add(100);
        al1.add("Java");
        al1.add("DSA");
        al1.add('I');
        System.out.println(al1);

        ArrayList al2 = new ArrayList<>();

        for(int i=0;i<3;i++){
            al2.add(sc.nextLine()+al1);
        }
        System.out.println(al2);
    }
}
