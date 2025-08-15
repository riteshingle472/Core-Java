package Collection;

import java.util.*;

public class CollectionInbuildMethod {
    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();

        al.add(19);
        al.add(29);
        al.add(77);
        al.add(47);
        al.add(47);
        al.add(83);
        al.add(54);
        al.add(66);
        System.out.println(al);
        System.out.println();
        Collections.sort(al);
        System.out.println(al);

        ArrayList<String>als = new ArrayList<>();
        als.add("Ritesh");
        als.add("Raju");
        als.add("Parth");
        als.add("Akash");
        als.add("Satyam");
        als.add("Shivansh");
        
        System.out.println(als);
        System.out.println();
        Collections.sort(als);
        System.out.println(als);

        int index = Collections.binarySearch(al, 47);
        System.out.println("KEY present in : "+index+" index");

        Collections.rotate(al, 3);
        System.out.println(al);

        Collections.shuffle(als);
        System.out.println(als);
    }
}
