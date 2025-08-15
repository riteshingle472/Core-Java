package Collection;

import java.util.*;
public class ArrayDequeue {
    public static void main(String[] args) {
        ArrayDeque al1 = new ArrayDeque();
        ArrayList al2 = new ArrayList();

        al1.add(100);
        al1.add(200);
        al1.addFirst(10);
        al1.addLast(20);
        al1.addFirst("Java");

        System.out.println("-----------------------------------------------");
        System.out.println(al1);

        al2.add(500);
        al2.addFirst(100);
        al2.add(200);
        al2.addAll(al1);
        al2.add("Nikal Lawde");
        

        System.out.println("------------------------------------------------");
        System.out.println(al2);
    }
}
