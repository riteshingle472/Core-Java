package IntroductionToAPIs;

import java.util.*;
import java.util.Arrays;
// import java.util.function.Predicate;
// import java.util.stream.*;

public class StreamMap {
    public static void main(String[] args) {
        List <Integer> list = Arrays.asList(1,10,8,4,9,16,3);
        
        list.stream().filter(n->n%2==0).sorted().forEach(i->System.out.print(i+" "));
        System.out.println();
        list.stream().filter(n->n%2==0).map(n->n*2).forEach(n->System.out.print(n+" "));
        System.out.println();
        list.stream().sorted().forEach(n->System.out.print(n+" "));

    }
}
