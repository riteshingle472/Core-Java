package Collection.Map;

import java.util.*;

public class MapDemo {
    public static void main(String[] args) {
        Map <Integer , String> map = new HashMap<>();

        map.put(1, "Ritesh");
        map.put(2, "Raju");
        map.put(3, "Rajdeep");
        map.put(4, "Akash");
        map.put(5, "Parth");

        System.out.println(map);

        Set<Map.Entry<Integer ,String>> enteries  = map.entrySet();

        Iterator<Map.Entry<Integer, String>> iterator = enteries.iterator();
        while(iterator.hasNext()){
            Map.Entry<Integer ,String> entry = iterator.next();
            System.out.println("Key-->"+entry.getKey()+" Val-->"+entry.getValue());
        }

        for(String val : map.values()){
            System.out.println(val);
        }
        //Java 8 version 
        map.forEach((k,v) -> System.out.println("Key ->> "+k+" Value->> "+v));
    }
    
}