package IntroductionToAPIs;

import java.util.*;
import java.util.Arrays;
// import java.util.stream.*;

public class StreamApi {
    public static void main(String[] args) {
        List <Integer> al = Arrays.asList(1,3,6,9,7,5,2,4,8);
        long count = al.stream().count();
        //Stream<Integer> streamData = al.stream();
        //System.out.println(streamData);
       // long count = streamData.count();
        System.out.println(count);
        // Stream <Integer> sortedData = streamData.sorted();
        // sortedData.forEach(i->System.out.println(i));
        System.out.println();

        al.stream().sorted().forEach(n->System.out.print(n+" "));
        System.out.println();
        List<Integer> alist = Arrays.asList(12,11,9,8,7,6,5,4,3,2,1,10);
        System.out.println();
        alist.stream().sorted().forEach(n->System.out.println(n+" "));

        List<Double> list = Arrays.asList(9.22,8.34,7.12,6.97,5.53,4.1,3.22,2.91,1.19);
        list.stream().sorted().forEach(i->System.out.print(i+" "));
    }
}
