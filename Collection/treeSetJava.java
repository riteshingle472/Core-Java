package Collection;

import java.util.*;

public class treeSetJava {
    public static void main(String[] args) {
        
        TreeSet<String > ts = new TreeSet<>();

        ts.add("Ritesh Ingle");
        ts.add("Krishna");
        ts.add("Raju");
        ts.add("Rajoriya");
        ts.add("Rajdeep");
        // ts.add("Parth");
        ts.add("Akash");
        ts.add("kalu Don");
        ts.add("Pallu");
        ts.add("Durgesh");

        System.out.println(ts);

        ts.add("Arun");
        System.out.println(ts);

        /*SortedSet ss = new TreeSet<>();

        ss.add(100);
        ss.add(500);
        ss.add(150);
        ss.add(570);
        ss.add(650);
        ss.add(950);
        System.out.println(ss);*/
    }
}
