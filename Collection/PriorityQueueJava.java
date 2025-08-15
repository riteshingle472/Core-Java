package Collection;

import java.util.*;

public class PriorityQueueJava {
    public static void main(String[] args) {
        PriorityQueue pq = new PriorityQueue();

        pq.add(100);
        pq.add(500);
        pq.add(150);
        pq.add(570);
        pq.add(650);
        pq.add(950);

        System.out.println(pq);
        pq.add(100);
        System.out.println("_----------------------------------------------");
        System.out.println(pq);
     
           
    }
}
